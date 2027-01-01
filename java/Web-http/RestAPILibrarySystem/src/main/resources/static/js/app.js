(() => {
  "use strict";

  const CONFIG = window.LIBRARY_CONFIG || {};
  const ENDPOINTS = Array.isArray(CONFIG.booksEndpoints) && CONFIG.booksEndpoints.length
    ? CONFIG.booksEndpoints
    : ["/api/books", "/books"];

  const demoBooks = [
    { id: "demo-1", title: "Projekt Hail Mary", author: "Andy Weir", genre: "Science fiction", year: 2021, isbn: "978-83-8210-123-4", available: true },
    { id: "demo-2", title: "Solaris", author: "Stanisław Lem", genre: "Science fiction", year: 1961, isbn: "978-83-08-06077-8", available: true },
    { id: "demo-3", title: "Wiedźmin: Ostatnie życzenie", author: "Andrzej Sapkowski", genre: "Fantasy", year: 1993, isbn: "978-83-7578-063-5", available: false },
    { id: "demo-4", title: "Atomowe nawyki", author: "James Clear", genre: "Popularnonaukowa", year: 2018, isbn: "978-83-8135-083-3", available: true },
    { id: "demo-5", title: "Zbrodnia i kara", author: "Fiodor Dostojewski", genre: "Literatura piękna", year: 1866, isbn: "978-83-08-06456-1", available: true },
    { id: "demo-6", title: "Diuna", author: "Frank Herbert", genre: "Science fiction", year: 1965, isbn: "978-83-8008-220-0", available: false },
    { id: "demo-7", title: "Hobbit", author: "J.R.R. Tolkien", genre: "Fantasy", year: 1937, isbn: "978-83-240-2657-1", available: true },
    { id: "demo-8", title: "Sapiens. Od zwierząt do bogów", author: "Yuval Noah Harari", genre: "Historia", year: 2011, isbn: "978-83-240-4267-9", available: true }
  ];

  const state = {
    books: [],
    endpoint: null,
    connected: false,
    demoMode: false,
    filter: "all",
    query: "",
    sort: "recent",
    activeBook: null,
    lastError: null
  };

  const $ = (selector, root = document) => root.querySelector(selector);
  const $$ = (selector, root = document) => [...root.querySelectorAll(selector)];
  const escapeHtml = (value) => String(value ?? "").replace(/[&<>"']/g, (char) => ({
    "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#39;"
  })[char]);

  function icon(name) {
    const icons = {
      eye: '<svg viewBox="0 0 24 24" aria-hidden="true"><path d="M2.8 12s3.2-6 9.2-6 9.2 6 9.2 6-3.2 6-9.2 6-9.2-6-9.2-6Z"/><circle cx="12" cy="12" r="2.5"/></svg>',
      book: '<svg viewBox="0 0 24 24" aria-hidden="true"><path d="M4 5.5A2.5 2.5 0 0 1 6.5 3H20v16H6.5A2.5 2.5 0 0 0 4 21.5v-16Z"/><path d="M4 5.5v16M8 7h8"/></svg>',
      arrow: '<svg viewBox="0 0 24 24" aria-hidden="true"><path d="M5 12h14m-6-6 6 6-6 6"/></svg>'
    };
    return icons[name] || "";
  }

  function normalizeBook(raw, index = 0) {
    const pick = (...keys) => {
      for (const key of keys) {
        if (raw && raw[key] !== undefined && raw[key] !== null && raw[key] !== "") return raw[key];
      }
      return "";
    };

    const title = pick("title", "name", "nazwa", "tytul", "tytuł", "bookTitle", "titleBook") || "Bez tytułu";
    const author = pick("author", "autor", "authorName", "imieNazwiskoAutora") || "Nieznany autor";
    const rawStatus = String(pick("status", "bookStatus", "stan") || "").toLocaleLowerCase("pl");
    let availableValue = pick("available", "isAvailable", "dostepna", "dostępna", "is_available");
    if (availableValue === "") {
      const borrowedValue = pick("borrowed", "isBorrowed", "wypozyczona", "wypożyczona");
      if (borrowedValue !== "") availableValue = !toBoolean(borrowedValue);
    }
    let available;
    if (availableValue !== "") {
      available = toBoolean(availableValue);
    } else if (rawStatus) {
      available = !/(wypo|borrow|niedost|unavailable|zajęt|zajet)/i.test(rawStatus);
    } else {
      available = true;
    }

    return {
      id: pick("id", "bookId", "idBook", "ksiazkaId", "idKsiazki") || `book-${index}-${String(title).length}`,
      title: String(title),
      author: String(author),
      isbn: String(pick("isbn", "ISBN") || ""),
      genre: String(pick("genre", "category", "gatunek", "kategoria") || "Literatura piękna"),
      year: pick("year", "publicationYear", "releaseYear", "rokWydania", "rok") || "",
      available,
      raw
    };
  }

  function toBoolean(value) {
    if (typeof value === "boolean") return value;
    if (typeof value === "number") return value !== 0;
    return !["false", "0", "no", "nie", "borrowed", "wypożyczona", "wypozyczona"].includes(String(value).toLocaleLowerCase("pl"));
  }

  function extractBooks(payload) {
    if (Array.isArray(payload)) return payload;
    if (payload && Array.isArray(payload.content)) return payload.content;
    if (payload && Array.isArray(payload.books)) return payload.books;
    if (payload && Array.isArray(payload.data)) return payload.data;
    if (payload && Array.isArray(payload.książki)) return payload.książki;
    if (payload && Array.isArray(payload.ksiazki)) return payload.ksiazki;
    return [];
  }

  function joinUrl(path) {
    const base = String(CONFIG.apiBaseUrl || "").replace(/\/$/, "");
    return `${base}${path.startsWith("/") ? path : `/${path}`}`;
  }

  async function fetchWithTimeout(url, options = {}) {
    const controller = new AbortController();
    const timeout = window.setTimeout(() => controller.abort(), Number(CONFIG.requestTimeoutMs) || 10000);
    try {
      return await fetch(url, {
        ...options,
        signal: controller.signal,
        headers: { Accept: "application/json", ...(options.headers || {}) },
        credentials: "same-origin"
      });
    } finally {
      window.clearTimeout(timeout);
    }
  }

  async function loadBooks() {
    let lastError = null;
    for (const endpoint of ENDPOINTS) {
      try {
        const response = await fetchWithTimeout(joinUrl(endpoint));
        if (response.status === 404) continue;
        if (!response.ok) {
          const error = new Error(response.status === 401 || response.status === 403
            ? "API wymaga autoryzacji (401/403)."
            : `API zwróciło błąd HTTP ${response.status}.`);
          error.status = response.status;
          throw error;
        }
        const payload = await response.json();
        state.endpoint = endpoint;
        state.connected = true;
        state.demoMode = false;
        state.lastError = null;
        return extractBooks(payload).map(normalizeBook);
      } catch (error) {
        lastError = error;
        if (error.status === 401 || error.status === 403) break;
      }
    }

    state.connected = false;
    state.demoMode = true;
    state.lastError = lastError;
    state.endpoint = null;
    updateConnection(false, lastError);
    return loadDemoBooks();
  }

  function loadDemoBooks() {
    try {
      const stored = localStorage.getItem("library-demo-books");
      if (stored) {
        const parsed = JSON.parse(stored);
        if (Array.isArray(parsed)) return parsed.map(normalizeBook);
      }
    } catch (error) {
      console.warn("Nie udało się odczytać lokalnych danych demonstracyjnych:", error);
    }
    return demoBooks.map(normalizeBook);
  }

  function saveDemoBooks() {
    try {
      localStorage.setItem("library-demo-books", JSON.stringify(state.books));
    } catch (error) {
      console.warn("Nie udało się zapisać lokalnych danych demonstracyjnych:", error);
    }
  }

  function updateConnection(connected, error = null) {
    const pill = $("#connectionPill");
    const label = $("#connectionText");
    if (!pill || !label) return;
    pill.classList.toggle("is-online", connected);
    pill.classList.toggle("is-demo", !connected);
    if (connected) {
      label.textContent = "API połączone";
      pill.title = `Dane pobrane z ${state.endpoint}`;
    } else if (error && (error.status === 401 || error.status === 403)) {
      label.textContent = "Wymagane logowanie";
      pill.title = "Serwer odrzucił żądanie. Sprawdź konfigurację Spring Security.";
    } else {
      label.textContent = "Tryb demonstracyjny";
      pill.title = "Nie udało się połączyć z API. Wyświetlane są przykładowe dane.";
    }
  }

  function getStats() {
    const total = state.books.length;
    const available = state.books.filter((book) => book.available).length;
    const authors = new Set(state.books.map((book) => book.author.trim().toLocaleLowerCase("pl")).filter(Boolean)).size;
    return { total, available, borrowed: total - available, authors };
  }

  function renderStats() {
    const stats = getStats();
    $("#totalBooks").textContent = stats.total.toLocaleString("pl-PL");
    $("#availableBooks").textContent = stats.available.toLocaleString("pl-PL");
    $("#borrowedBooks").textContent = stats.borrowed.toLocaleString("pl-PL");
    $("#authorCount").textContent = stats.authors.toLocaleString("pl-PL");
    $("#navBookCount").textContent = stats.total;
    $("#allCount").textContent = stats.total;
    $("#footerCount").textContent = `${stats.total} ${pluralize(stats.total, "książka", "książki", "książek")} w Twojej kolekcji`;
  }

  function pluralize(number, one, few, many) {
    if (number === 1) return one;
    const lastTwo = number % 100;
    const last = number % 10;
    if (last >= 2 && last <= 4 && !(lastTwo >= 12 && lastTwo <= 14)) return few;
    return many;
  }

  function getVisibleBooks() {
    const query = state.query.trim().toLocaleLowerCase("pl");
    let books = state.books.filter((book) => {
      const matchesFilter = state.filter === "all" || (state.filter === "available" ? book.available : !book.available);
      const matchesQuery = !query || `${book.title} ${book.author} ${book.isbn} ${book.genre}`.toLocaleLowerCase("pl").includes(query);
      return matchesFilter && matchesQuery;
    });
    books = [...books];
    if (state.sort === "title") books.sort((a, b) => a.title.localeCompare(b.title, "pl"));
    if (state.sort === "author") books.sort((a, b) => a.author.localeCompare(b.author, "pl"));
    if (state.sort === "recent") books.sort((a, b) => Number(b.year || 0) - Number(a.year || 0));
    return books;
  }

  function coverTheme(book) {
    const genre = book.genre.toLocaleLowerCase("pl");
    if (genre.includes("fantasy")) return "cover-violet";
    if (genre.includes("science") || genre.includes("fiction")) return "cover-blue";
    if (genre.includes("krym")) return "cover-rust";
    if (genre.includes("hist")) return "cover-olive";
    if (genre.includes("popular")) return "cover-sand";
    const themes = ["cover-rose", "cover-olive", "cover-sand", "cover-blue"];
    const seed = [...book.title].reduce((sum, char) => sum + char.charCodeAt(0), 0);
    return themes[seed % themes.length];
  }

  function initials(author) {
    return author.split(/\s+/).filter(Boolean).slice(0, 2).map((part) => part[0]).join("").toLocaleUpperCase("pl") || "?";
  }

  function renderBookCard(book, index) {
    const available = book.available;
    const theme = coverTheme(book);
    const title = escapeHtml(book.title);
    const author = escapeHtml(book.author);
    const genre = escapeHtml(book.genre);
    const year = escapeHtml(book.year || "—");
    return `
      <article class="book-card" style="--card-index:${index}" data-book-id="${escapeHtml(book.id)}">
        <button class="book-card-open" type="button" data-open-book="${escapeHtml(book.id)}" aria-label="Zobacz szczegóły: ${title}">
          <div class="book-cover ${theme}">
            <div class="cover-topline"><span>LIBRARY EDITION</span><span>№ ${String(index + 1).padStart(2, "0")}</span></div>
            <div class="cover-art"><span class="cover-art-circle"></span><span class="cover-art-line"></span><span class="cover-art-sun"></span></div>
            <div class="cover-title">${title}</div>
            <div class="cover-author">${author}</div>
            <div class="cover-bottomline"><span>${genre.toLocaleUpperCase("pl")}</span><span>✦</span></div>
            <span class="cover-spine"></span>
          </div>
          <div class="book-card-info"><div class="book-card-title-row"><h3>${title}</h3><span class="card-arrow">↗</span></div><p class="book-author">${author}</p><div class="book-card-bottom"><span class="book-genre">${genre}</span><span class="book-year">${year}</span></div></div>
        </button>
        <div class="book-card-status ${available ? "status-available" : "status-borrowed"}"><span class="status-dot"></span>${available ? "Dostępna" : "Wypożyczona"}</div>
      </article>`;
  }

  function renderBooks() {
    const grid = $("#booksGrid");
    const visible = getVisibleBooks();
    grid.innerHTML = visible.map(renderBookCard).join("");
    grid.setAttribute("aria-busy", "false");
    $("#emptyState").hidden = visible.length > 0;
    grid.hidden = visible.length === 0;
    $("#resultsLabel").textContent = `Wyświetlasz ${visible.length} z ${state.books.length} ${pluralize(state.books.length, "pozycji", "pozycji", "pozycji")}`;
    $$("[data-filter]").forEach((button) => {
      const selected = button.dataset.filter === state.filter;
      button.classList.toggle("is-selected", selected);
      button.setAttribute("aria-pressed", String(selected));
    });
    renderStats();
  }

  function showToast(message, type = "success") {
    const region = $("#toastRegion");
    const toast = document.createElement("div");
    toast.className = `toast toast-${type}`;
    toast.innerHTML = `<span class="toast-symbol">${type === "error" ? "!" : "✓"}</span><span>${escapeHtml(message)}</span>`;
    region.appendChild(toast);
    window.setTimeout(() => {
      toast.classList.add("toast-out");
      window.setTimeout(() => toast.remove(), 250);
    }, 3400);
  }

  function openBookModal() {
    $("#bookModal").hidden = false;
    document.body.classList.add("modal-open");
    window.setTimeout(() => $("#bookTitle").focus(), 60);
  }

  function closeBookModal() {
    $("#bookModal").hidden = true;
    document.body.classList.remove("modal-open");
    $("#bookForm").reset();
    $("#saveBookButton").disabled = false;
    $("#saveBookButton").innerHTML = 'Zapisz książkę <svg viewBox="0 0 24 24" aria-hidden="true"><path d="M5 12h14m-6-6 6 6-6 6"/></svg>';
  }

  function openDetails(bookId) {
    const book = state.books.find((item) => String(item.id) === String(bookId));
    if (!book) return;
    state.activeBook = book;
    const theme = coverTheme(book);
    const title = escapeHtml(book.title);
    const author = escapeHtml(book.author);
    const available = book.available;
    $("#bookDetailsContent").innerHTML = `
      <div class="details-layout">
        <div class="details-cover book-cover ${theme}">
          <div class="cover-topline"><span>LIBRARY EDITION</span><span>✦</span></div><div class="cover-art"><span class="cover-art-circle"></span><span class="cover-art-line"></span><span class="cover-art-sun"></span></div>
          <div class="cover-title">${title}</div><div class="cover-author">${author}</div><div class="cover-bottomline"><span>${escapeHtml(book.genre).toLocaleUpperCase("pl")}</span><span>✦</span></div><span class="cover-spine"></span>
        </div>
        <div class="details-copy"><div class="eyebrow"><span class="eyebrow-line"></span> SZCZEGÓŁY POZYCJI</div><h2 id="detailsTitle">${title}<span>.</span></h2><p class="details-author">${author}</p>
          <span class="book-card-status ${available ? "status-available" : "status-borrowed"}"><span class="status-dot"></span>${available ? "Dostępna" : "Wypożyczona"}</span>
          <div class="details-facts"><div><span>Gatunek</span><strong>${escapeHtml(book.genre)}</strong></div><div><span>Rok wydania</span><strong>${escapeHtml(book.year || "Nie podano")}</strong></div><div><span>ISBN</span><strong>${escapeHtml(book.isbn || "Nie podano")}</strong></div></div>
          <p class="details-hint">${state.demoMode ? "To przykładowy widok danych. Po połączeniu API szczegóły będą pobierane z Twojej bazy." : "Informacje pochodzą bezpośrednio z Twojego API."}</p>
        </div>
      </div>`;
    $("#detailsModal").hidden = false;
    document.body.classList.add("modal-open");
  }

  function closeDetails() {
    $("#detailsModal").hidden = true;
    document.body.classList.remove("modal-open");
    state.activeBook = null;
  }

  function buildBookPayload(formData) {
    const fields = CONFIG.bookPayloadFields || {};
    const values = {
      title: formData.get("title").trim(),
      author: formData.get("author").trim(),
      isbn: formData.get("isbn").trim(),
      genre: formData.get("genre"),
      year: formData.get("year") ? Number(formData.get("year")) : null,
      available: CONFIG.newBookAvailableValue !== undefined ? CONFIG.newBookAvailableValue : true
    };
    const payload = {};
    Object.entries(values).forEach(([key, value]) => {
      const target = fields[key];
      if (target && value !== null && value !== "") payload[target] = value;
    });
    return payload;
  }

  async function createBook(formData) {
    const payload = buildBookPayload(formData);
    if (state.connected && state.endpoint) {
      const response = await fetchWithTimeout(joinUrl(state.endpoint), {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload)
      });
      if (!response.ok) {
        const body = await response.text().catch(() => "");
        throw new Error(body || `Nie udało się dodać książki (HTTP ${response.status}).`);
      }
      let created = payload;
      if (response.status !== 204) {
        const text = await response.text();
        if (text) {
          try { created = JSON.parse(text); } catch { /* serwer mógł zwrócić zwykły tekst */ }
        }
      }
      const normalized = normalizeBook(created, state.books.length);
      if (!normalized.id || String(normalized.id).startsWith("book-")) normalized.id = `local-${Date.now()}`;
      state.books.unshift(normalized);
      showToast("Książka została dodana do katalogu.");
    } else {
      const localBook = normalizeBook({ ...payload, id: `demo-${Date.now()}` }, state.books.length);
      state.books.unshift(localBook);
      saveDemoBooks();
      showToast("Dodano książkę w trybie demonstracyjnym.");
    }
    closeBookModal();
    state.filter = "all";
    state.query = "";
    $("#searchInput").value = "";
    renderBooks();
  }

  function bindEvents() {
    $("#addBookButton").addEventListener("click", openBookModal);
    $("#catalogAddButton").addEventListener("click", openBookModal);
    $("#emptyAddButton").addEventListener("click", openBookModal);
    $("#closeModalButton").addEventListener("click", closeBookModal);
    $("#cancelModalButton").addEventListener("click", closeBookModal);
    $("#closeDetailsButton").addEventListener("click", closeDetails);
    $("#bookModal").addEventListener("click", (event) => { if (event.target === $("#bookModal")) closeBookModal(); });
    $("#detailsModal").addEventListener("click", (event) => { if (event.target === $("#detailsModal")) closeDetails(); });

    $("#bookForm").addEventListener("submit", async (event) => {
      event.preventDefault();
      if (!event.currentTarget.reportValidity()) return;
      const button = $("#saveBookButton");
      button.disabled = true;
      button.textContent = "Zapisywanie…";
      try {
        await createBook(new FormData(event.currentTarget));
      } catch (error) {
        console.error(error);
        showToast(error.message || "Nie udało się zapisać książki.", "error");
        button.disabled = false;
        button.innerHTML = 'Spróbuj ponownie <svg viewBox="0 0 24 24" aria-hidden="true"><path d="M5 12h14m-6-6 6 6-6 6"/></svg>';
      }
    });

    $$("[data-filter]").forEach((button) => button.addEventListener("click", () => {
      state.filter = button.dataset.filter;
      renderBooks();
    }));
    $("#searchInput").addEventListener("input", (event) => {
      state.query = event.target.value;
      renderBooks();
    });
    $("#sortSelect").addEventListener("change", (event) => {
      state.sort = event.target.value;
      renderBooks();
    });
    $("#booksGrid").addEventListener("click", (event) => {
      const button = event.target.closest("[data-open-book]");
      if (button) openDetails(button.dataset.openBook);
    });

    $("[data-coming-soon]").forEach((link) => link.addEventListener("click", (event) => {
      event.preventDefault();
      showToast(`Moduł „${link.dataset.comingSoon}” będzie dostępny w kolejnej wersji.`, "info");
    }));

    $("#mobileMenuButton").addEventListener("click", () => {
      $("#sidebar").classList.add("sidebar-open");
      $("#sidebarScrim").classList.add("is-visible");
    });
    $("#sidebarScrim").addEventListener("click", closeSidebar);
    $$(".main-nav .nav-link:not(.is-disabled)").forEach((link) => link.addEventListener("click", () => {
      $$(".main-nav .nav-link").forEach((item) => item.classList.remove("is-active"));
      link.classList.add("is-active");
      closeSidebar();
    }));

    document.addEventListener("keydown", (event) => {
      if ((event.metaKey || event.ctrlKey) && event.key.toLowerCase() === "k") {
        event.preventDefault();
        $("#searchInput").focus();
      }
      if (event.key === "Escape") {
        if (!$("#bookModal").hidden) closeBookModal();
        if (!$("#detailsModal").hidden) closeDetails();
        closeSidebar();
      }
    });
  }

  function closeSidebar() {
    $("#sidebar").classList.remove("sidebar-open");
    $("#sidebarScrim").classList.remove("is-visible");
  }

  function setDate() {
    const now = new Date();
    $("#todayLabel").textContent = new Intl.DateTimeFormat("pl-PL", { day: "numeric", month: "long", year: "numeric" }).format(now);
    $("#yearNow").textContent = now.getFullYear();
  }

  async function init() {
    setDate();
    bindEvents();
    state.books = await loadBooks();
    updateConnection(state.connected, state.lastError);
    renderBooks();
    if (state.demoMode) {
      console.info("Library działa w trybie demonstracyjnym. Sprawdź ścieżki API w /js/config.js.");
    }
  }

  document.addEventListener("DOMContentLoaded", init);
})();
