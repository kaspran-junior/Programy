/*
 * Konfiguracja połączenia frontendu z REST API.
 *
 * Domyślnie frontend próbuje kolejno: /api/books oraz /books.
 * Jeżeli Twój BookController używa innej ścieżki, zmień booksEndpoints.
 * Przy uruchomieniu frontendu i backendu w tej samej aplikacji Spring Boot
 * pozostaw apiBaseUrl jako pusty tekst (same-origin).
 */
window.LIBRARY_CONFIG = {
  apiBaseUrl: "",
  booksEndpoints: ["/api/books", "/books"],
  requestTimeoutMs: 10000,

  // Nazwy pól wysyłanych w POST. Dopasuj je do pól swojego BookDTO/encji.
  bookPayloadFields: {
    title: "title",
    author: "author",
    isbn: "isbn",
    genre: "genre",
    year: "year",
    available: "available"
  },

  // Wartość domyślna statusu nowej książki.
  newBookAvailableValue: true
};
