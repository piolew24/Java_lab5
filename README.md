# Problem Plecakowy

Program rozwiązujący problem nieograniczonego problemu plecakowego. (unbounded knapsack problem) przy użyciu heurystyki zachłannej.

## Opis problemu

Problem plecakowy to klasyczny problem optymalizacyjny polegający na wyborze przedmiotów o określonych wagach i wartościach w taki sposób, aby zmaksymalizować całkowitą wartość przedmiotów umieszczonych w plecaku, nie przekraczając jego pojemności. W wersji nieograniczonej każdy typ przedmiotu można wybrać wielokrotnie.

## Algorytm

Program używa **heurystyki zachłannej** do rozwiązania problemu:

1. **Generowanie przedmiotów** - Losowe generowanie `n` typów przedmiotów z wagami i wartościami w określonym zakresie
2. **Sortowanie** - Sortowanie przedmiotów według:
   - Malejącego stosunku wartości do wagi (value/weight)
   - Malejącej wartości (gdy stosunek jest równy)
   - Rosnącej wagi (gdy wartość jest równa)
3. **Pakowanie** - Zachłanny wybór przedmiotów w kolejności sortowania, aż do wyczerpania pojemności plecaka


## Funkcje głównych klas

### Problem
- `Problem(numberOfTypes, seed, lowerBound, upperBound)` - Konstruktor z seed'em dla powtarzalności
- `Problem(numberOfTypes, lowerBound, upperBound)` - Konstruktor bez seed'u
- `Solve(capacity)` - Rozwiązuje problem dla danej pojemności plecaka
- `getWeights()`, `getValues()` - Getter'y dla listy wag i wartości

### Result
- `getItemNumbers()` - Numery wybranych przedmiotów
- `getQuantities()` - Ilości każdego przedmiotu
- `getTotalWeight()` - Całkowita waga pakowania
- `getTotalValue()` - Całkowita wartość pakowania
- `getCapacity()` - Pojemność plecaka

## Kompilacja i uruchomienie

### Wymagania
- Java 8 lub wyższa
- JUnit 5 (do uruchamiania testów)

### Kompilacja
```bash
javac src/*.java
```

### Uruchomienie
```bash
java -cp src Main
```

Program poprosi o podanie:
1. Liczby typów przedmiotów
2. Seed'u (dla powtarzalności losowania)
3. Pojemności plecaka

### Przykład
```
Give number of items:
3
Give seed:
42
Give knapsack capacity:
25

No: 0 v: 4 w: 3
No: 1 v: 5 w: 4
No: 2 v: 3 w: 2

No: 0 v: 4 w: 3
No: 0 v: 4 w: 3
No: 0 v: 4 w: 3
No: 0 v: 4 w: 3
No: 0 v: 4 w: 3
No: 0 v: 4 w: 3
No: 0 v: 4 w: 3
No: 0 v: 4 w: 3
No: 1 v: 5 w: 4
Weight: 28
Value: 37
```

## Testy

### Uruchomienie testów
```bash
javac -cp ".:junit-jupiter-api-5.x.x.jar" src/*.java
java -cp ".:junit-jupiter-api-5.x.x.jar:junit-jupiter-engine-5.x.x.jar" org.junit.platform.console.ConsoleLauncher --scan-classpath
```

### Pokrycie testów
Program zawiera testy sprawdzające:
- Wybranie co najmniej jednego przedmiotu, gdy jest to możliwe
- Brak przedmiotów, gdy pojemność jest zbyt mała
- Prawidłowość wag i wartości w określonym zakresie
- Poprawność obliczenia całkowitej wagi i wartości

## Uwagi

- Program wykorzystuje heurystykę zachłanną, która nie gwarantuje rozwiązania optymalnego dla wszystkich przypadków
- Seed umożliwia powtarzalność wyników - ta sama kombinacja parametrów zawsze zwróci ten sam wynik
- Wszystkie listy zwracane przez gettery są niemodyfikowalne (unmodifiable collections)
