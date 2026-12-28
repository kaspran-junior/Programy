
import turtle

# Ustawienia rysowania
skala = 1

wn = turtle.Screen()
a = turtle.Turtle()
a.speed(0)  # najszybsze rysowanie


def fd(dlugosc):
    """Ruch o długość pomnożoną przez skalę."""
    a.forward(dlugosc * skala)

# Pozycja początkowa
a.penup()
a.backward(500)
a.left(90)
a.backward(500)
a.right(90)
a.pendown()


def tr():
    """Czerwony trójkąt."""
    a.color("black", "red")
    a.begin_fill()
    for _ in range(3):
        fd(50)
        a.left(120)
    a.end_fill()


def tr_bl():
    """Biały trójkąt."""
    a.left(60)
    a.color("black", "white")
    a.begin_fill()
    for _ in range(3):
        fd(50)
        a.left(120)
    a.end_fill()
    a.right(60)


def seg():
    """Podstawowy segment fraktalu."""
    tr()
    fd(50)
    tr_bl()
    tr()
    a.left(120)
    fd(50)
    a.right(120)
    tr()
    a.right(60)
    fd(50)
    a.left(60)
    fd(50)


def segment(poziom):
    """
    Rysuje segment o podanym poziomie.
    Zastępuje osobne funkcje seg2(), seg3(), ..., seg99().
    """
    if poziom == 1:
        seg()
        return

    # Trzy kopie segmentu niższego poziomu,
    # rozdzielone przejściami o podwajanej długości.
    segment(poziom - 1)
    segment(poziom - 1)

    dlugosc = 50 * (2 ** (poziom - 1))
    a.left(120)
    fd(dlugosc)
    a.left(60)
    fd(dlugosc)
    a.left(180)

    segment(poziom - 1)

    a.right(120)
    fd(dlugosc)
    a.left(120)
    fd(dlugosc)


try:
    poziom = int(input("Podaj poziom fraktalu (1-99): "))

    if not 1 <= poziom <= 99:
        print("Poziom musi być liczbą od 1 do 99.")
    else:
        if poziom > 8:
            print(
                "Uwaga: ten algorytm wykonuje bardzo dużo operacji. "
                "Poziomy powyżej 8 mogą działać bardzo długo."
            )
        wn = turtle.Screen()
        a = turtle.Turtle()
        segment(poziom)

except ValueError:
    print("Wpisz poprawną liczbę całkowitą.")

