# Projekt 5 (2 punkty)

## Zadanie **AL5.2.**

Celem zadania jest sprawdzenie liczby kolizji w haszowaniu ciągu kluczy (które są napisami) z łańcuchową metodą usuwania kolizji. Nie będziemy jednak wykonywać wstawiania a tylko zliczymy liczbę kolizji na każdej pozycji tablicy z haszowaniem, czyli długość listy, jaka powstałaby w tym miejscu gdybyśmy rzeczywiście wykonali wstawianie. W tym celu należy zadeklarować tablicę `T[m]` liczb całkowitych, gdzie `T[i]` ma zawierać liczbę tych kluczy `k`, dla których `h(k)=i`. Czyli najpierw trzeba wyzerować tablicę `T`, a potem dla kolejnych kluczy `k` wyliczać `h(k)` i zwiększać `T[h(k)]` o `1`. Dla kontroli wydrukować dla każdego klucza `k` wyliczoną wartość `h(k)`. Na koniec wypisać, jaka jest:

* liczba zerowych pozycji w tablicy `T`;
* maksymalna wartość w `T`;
* średnia wartość pozycji niezerowych.

Przeprowadzić testy próbne dla małych danych i również dla dużych ($> 1000$) wartości $m$ ("korzystnych" - liczba pierwsza i "niekorzystnych" - potęga dwójki), zakładając, że wstawiamy około $2 \cdot m$ kluczy.

Klucze-napisy do testowania są w pliku [3700.txt](./3700.txt). Wykaz liczb pierwszych (przydatnych przy doborze rozmiaru tablicy): [pierwsze.txt](./pierwsze.txt).

Przykładowe schematy konwersji napisu na liczbę:

* `abcdef... --> ((256*a+b) XOR (256*c+d)) XOR (256*e+f) ...`
* `abc...x --> (...((S*a+b)*S+c)*S+ ... )*S +x`

W drugim schemacie `S` to przykładowa stała nieokrągła w systemie dwójkowym (np. `111`). Działania wykonujemy na długich liczbach bez znaku, ignorując przepełnienia. Nie powinny tu pojawiać się liczby ujemne!

Po przekształceniu napisu na liczbę stosujemy np. haszowanie modularne, czyli `h(napis) = liczba(napis)%m`.
