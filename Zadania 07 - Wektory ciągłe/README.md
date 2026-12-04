# Zadania 7 (rozkład normalny dwuwymiarowy, rozkład warunkowy)

Zapoznaj się z wykładem *Gauss wielowymiarowy* oraz skryptem *Gauss Wielowymiarowy.R* i zrób poniższe zadania.

**1.** Macierz $\Sigma$ jest macierzą kowariancji wektora $(X, Y)$. Wyznacz $\text{Var}(X)$, $\text{Var}(Y)$, współczynnik korelacji $\rho$ oraz zapisz macierz korelacji wektora $(X, Y)$.

a) $\Sigma = \begin{bmatrix} 4 & 3 \\ 3 & 9 \end{bmatrix}$

b) $\Sigma = \begin{bmatrix} 1 & 0.8 \\ 0.8 & 1 \end{bmatrix}$

**2.** Macierz $\Sigma$ jest macierzą kowariancji wektora $(X, Y)$. Wyznacz $\text{Var}(X)$, $\text{Var}(Y)$, współczynnik korelacji $\rho$ oraz zapisz macierz korelacji wektora $(X, Y)$.

a) $\Sigma = \begin{bmatrix} 0.9 & \frac{1}{3} \\ \frac{1}{3} & 0.3 \end{bmatrix}$

b) $\Sigma = \begin{bmatrix} 1 & 0.4 \\ 0.4 & 1 \end{bmatrix}$

**3.** Wektor $(X, Y)$ ma rozkład normalny $N(1, 2, 1, 3, 0.6)$, zapisz macierz kowariancji i macierz korelacji. Zapisz wzór gęstości wektora. Podaj parametry rozkładów brzegowych.

**4.** Wektor $(X, Y)$ ma rozkład normalny $N(5, 10, 2, 5, 0.8)$, zapisz macierz kowariancji i macierz korelacji. Zapisz wzór gęstości wektora. Podaj parametry rozkładów brzegowych.

## Praca z danymi wygenerowanymi z rozkładów

**5.** Wektor $(X, Y)$ ma rozkład dwuwymiarowy normalny o średniej $\mu = (0, 0)$ i macierzy kowariancji:
$$\Sigma = \begin{bmatrix} 1 & 0 \\ 0 & 4 \end{bmatrix}$$

a) Na rysunku jest niepełny wykres gęstości rozkładu wektora $(X, Y)$, utworzony za pomocą poniższego kodu:

```r
library(mvtnorm)
library(plotly)

mu <- c(0, 0)
sigma <- matrix(c(1, 0,
                  0, 4), nrow = 2)

# siatka do wykresu gęstości
x <- seq(-3, 3, length = 50)
y <- seq(-3, 3, length = 50)
grid <- expand.grid(x = x, y = y) # tworzy wszystkie kombinacje (x, y)

# wartości gęstości na siatce
z <- matrix(dmvnorm(grid, mean = mu, sigma = sigma),
            nrow = length(x), byrow = FALSE)

plot_ly(x = x, y = y, z = z) %>% add_surface()
```

Wykorzystując wiedzę o rozkładzie normalnym jednowymiarowym $N(\mu, \sigma^2)$, zmień tak siatkę, aby wykres nie był „ucięty”.

b) Wygeneruj próbę liczności $n = 100$ z rozkładu wektora $(X, Y)$. Narysuj wykres rozrzutu i kontury empiryczne gęstości. Do narysowania konturów wykorzystaj estymator jądrowy zaimplementowany w `MASS::kde2d()`. Jeśli skorzystasz z innej funkcji, sprawdź jaki wykorzystuje estymator.

> **Kontur** to poziomice gęstości – zbiór punktów, dla których funkcja przyjmuje taką samą wartość:
> $$\{(x, y) : f(x, y) = c\}$$
> dla różnych poziomów $c$.

Wykres obok przedstawia kontury empiryczne dla próby wygenerowanej z ziarnem `set.seed(123)`.

```r
library(MASS)
kde <- kde2d(x, y, n = 100)
contour(kde)
```

c) Porównaj kontury empiryczne z teoretycznymi. Zapisz odpowiedni kod w R.

**6.** Zapoznaj się z opisem funkcji `cov` i `cor` w R. Czy pod `cov` zaimplementowany jest estymator nieobciążony kowariancji, czy obciążony?

**7.** Wygeneruj próbę liczności $n = 100$ z rozkładu normalnego dwuwymiarowego o średniej $\mu = (0, 0)$ i macierzy kowariancji z Zadania 1.

a) Narysuj wykres gęstości.

b) Wyestymuj wektor wartości oczekiwanych, macierz kowariancji i macierz korelacji. Porównaj z rzeczywistymi wartościami.

c) Porównaj kontury teoretyczne (rozkładu z wyestymowanymi parametrami) z empirycznymi.

## Praca z danymi rzeczywistymi z pakietów R

**8.** Korzystając z danych `mtcars`, rozważ zmienne `mpg` (prędkość w milach na galon) oraz `hp` (moc silnika w koniach mechanicznych). Załóż, że zmienne mają łączny rozkład normalny dwuwymiarowy.

a) Wyestymuj wektor wartości oczekiwanych oraz macierz kowariancji.

b) Wyestymuj macierz korelacji oraz współczynnik korelacji.

c) Narysuj wykres rozrzutu z konturami empirycznymi i teoretycznymi gęstości rozkładu.

d) Oblicz prawdopodobieństwo, że losowy samochód będzie miał `mpg` powyżej 25 oraz jednocześnie `hp` poniżej 100 (zapisz prawdopodobieństwo jako całkę z gęstości i wykorzystaj do jej obliczenia funkcję `pmvnorm` z biblioteki `mvtnorm`).

**9.** Na podstawie zbioru danych `iris` porównaj rozkład zmiennych `Sepal.Length` oraz `Sepal.Width` w zależności od gatunku kwiatu (`Species`).

a) Dla każdego gatunku wyestymuj wektor wartości oczekiwanych oraz macierz kowariancji.

b) Wyestymuj współczynniki korelacji i porównaj je między gatunkami.

c) Narysuj wykres rozrzutu z konturami empirycznymi i teoretycznymi gęstości rozkładu, oddzielnie dla każdego gatunku.

**10.** Z pakietu `PerformanceAnalytics` wczytaj dane `edhec`, zawierające miesięczne log-zwroty wybranych strategii funduszy hedgingowych. Wybierz dwie zmienne: `Convertible.Arbitrage` oraz `Emerging.Markets`.

a) Wyestymuj wektor wartości oczekiwanych oraz macierz kowariancji.

b) Wyestymuj macierz korelacji oraz współczynnik korelacji.

c) Narysuj wykres rozrzutu z konturami empirycznymi i teoretycznymi gęstości rozkładu.

d) Sprawdź, czy rozkłady brzegowe można uznać za zgodne z rozkładem normalnym. Zrób wykresy diagnostyczne i dodatkowo test Shapiro-Wilka.

e) Oblicz prawdopodobieństwo, że jednocześnie obie strategie osiągną ujemne log-zwroty w danym miesiącu.

**11. (Zadanie dodatkowe)** W Zadaniach 8–10 zrób test Mardii na normalność rozkładu oraz QQ-ploty Mahalanobisa. Wykorzystaj funkcję `mvn` w bibliotece `MVN`.

```r
library(MVN)
mvn(data = df, mvnTest = "mardia",
    univariateTest = "AD",
    univariatePlot = "qq",
    multivariatePlot = "qq")
```

## Rozkłady warunkowe

**12.** Wektor $(X, Y)$ ma rozkład normalny $N(\mu_1, \mu_2, \sigma_1, \sigma_2, \rho) = N(0, 0, 1, 2, 0.5)$. Wyznacz gęstości rozkładów warunkowych:

a) $Y \mid X = 1$, $Y \mid X = 0$

b) $X \mid Y = -1$, $X \mid Y = 3$

> **Uwaga:** Gęstość warunkowa to unormowane cięcie gęstości łącznej:
> $$f(y \mid 1) = \frac{f(1, y)}{f_X(1)}$$

**13.** Wektor $(X, Y)$ ma rozkład $N(1, 2, 1, 3, 0.8)$. Wyznacz gęstości rozkładów warunkowych:

a) $X \mid Y = 10$, $X \mid Y = 2$, $X \mid Y = 15$

b) $Y \mid X = 5$, $Y \mid X = 1$, $Y \mid X = 10$

**14.** Przyjmijmy w Zadaniu 8, że rozkład łączny zmiennych (`mpg`, `hp`) jest rozkładem normalnym o wyestymowanej wartości oczekiwanej i macierzy kowariancji. Wyznacz gęstości rozkładów warunkowych $\text{mpg} \mid \text{hp} = 90$ oraz $\text{mpg} \mid \text{hp} = 180$. Na jednym wykresie narysuj obydwie gęstości warunkowe i gęstość zmiennej `mpg`. Czy są różnice w rozkładach? Jeśli tak, to co z nich wynika?
