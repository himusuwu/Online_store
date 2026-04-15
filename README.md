# Online Store — projekt (Java)

## O projekcie
Ten projekt zostal przygotowany jako **zadanie ze studiow** z przedmiotu GUI w jezyku Java.

Aplikacja przedstawia prosty system symulujacy dzialanie **sklepu internetowego**:
- zarzadzanie katalogiem produktow,
- obsluge kategorii, marzy, VAT i promocji,
- sortowanie i filtrowanie produktow,
- analize dostepnosci magazynowej,
- tworzenie i obsluge zamowien.

> To jest **przykladowe rozwiazanie** zadania — nie jest to jedyna mozliwa implementacja.

## Zakres funkcjonalnosci
- model sklepu (`OnlineStore`):
  - przechowywanie produktow w `EnumMap<Category, List<Product>>`, `Set<Product>` i `Map<String, Product>`,
  - dodawanie produktow z kontrola duplikatow po kodzie,
  - wyszukiwanie po kodzie i producencie,
  - lista promocji, top produktow, produktow do domowienia,
  - wyswietlanie statystyk i analiz opartych o `EnumSet`;
- model produktu (`Product`):
  - ceny zakupu i sprzedazy (z marza i VAT zaleznym od kategorii),
  - rabaty (`DiscountType`) i cena po obnizce,
  - stan magazynowy i status dostepnosci (`AvailabilityStatus`),
  - oceny uzytkownikow, liczba recenzji, zysk potencjalny,
  - kontrakty `Comparable<Product>`, `equals()` i `hashCode()`;
- zamowienia (`Order`, `OrderItem`, `OrderStatus`):
  - tworzenie zamowien klienta,
  - dodawanie pozycji z walidacja dostepnego stanu,
  - automatyczne zmniejszanie stanu magazynowego po sprzedazy,
  - liczenie wartosci zamowienia i statystyk kategorii,
  - statusy realizacji: od `NEW` do `DELIVERED` / `CANCELLED`;
- typy wyliczeniowe (`enum`):
  - `Category` z opisem, marza, stawka VAT i gwarancja,
  - `DiscountType` z mechanizmem procentowych rabatow,
  - `AvailabilityStatus` i `OrderStatus`.
- sortowanie niestandardowe (`ProductComparators`):
  - po nazwie, kodzie, cenie, kategorii, stanie magazynowym,
  - po producencie, ocenie, potencjalnym zysku,
  - komparator wielokryterialny (`multiCriteria`).

## Struktura projektu
- `src/task06/`:
  - `OnlineStore.java` — glowna logika sklepu + scenariusz demonstracyjny (`main`),
  - `Product.java` — model produktu,
  - `Order.java`, `OrderItem.java` — model zamowien,
  - `ProductComparators.java` — komparatory dla produktow,
  - `Category.java`, `DiscountType.java`, `AvailabilityStatus.java`, `OrderStatus.java` — enumy domenowe.
- `build/` — katalog na skompilowane klasy.

## Kompilacja i uruchomienie
W katalogu projektu:

```bash
javac -d build src/task06/*.java
java -cp build task06.OnlineStore
```

## Uwagi
- Projekt ma charakter edukacyjny i demonstracyjny.
- Kod celowo unika Stream API, aby cwiczyc klasyczne petle, kolekcje i podstawy OOP.