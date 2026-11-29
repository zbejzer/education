# Projekt 4 (5 punktów)

Należy wybrać tylko _**jedno**_ zadanie spośród AL4.1. - AL4.2.
(notatki z wykładu - fragmenty [pseudokodu](https://inf.ug.edu.pl/~pmp/Z/ASDwyklad/listy20Lnotatki2024.pdf), [wskazówki](https://mdl.ug.edu.pl/pluginfile.php/580114/mod_assign/intro/listyWsk.pdf))

## Zadanie **AL4.1.** (maks. 4 punkty)

Zaimplementuj strukturę listy dowiązaniowej (jednokierunkowej lub dwukierunkowej) niecyklicznej, bez wartownika, której elementami są słowa (czyli ciągi znaków), oraz operacje:

1. (3 pkt.)  
    `wstaw(s, L)` - wstawia słowo `s` na początek listy `L`,  
    `drukuj(L)` - wypisuje elementy listy `L`,  
    `szukaj(s, L)` - zwraca wskaźnik na węzeł listy zawierający słowo `s` o ile takie słowo znajduje się na liście `L`, w przeciwnym wypadku zwraca `NULL`,  
    `usuń(s, L)` - usuwa z listy L węzeł zawierający słowo `s` o ile takie słowo znajduje się na liście,

2. (0.5 pkt.)  
    `bezpowtorzeń(L)` - tworzy kopię listy `L`, ale bez powtórzeń słów; zwraca wskaźnik na utworzoną kopię. Lista `L` pozostaje bez zmiany.

3. (0.5 pkt.)  
    `scal(L1, L2)` - tworzy listę `L3` zawierającą wszystkie słowa z list `L1` i `L2` (również ze wszystkimi powtórzeniami); zwraca wskaźnik na utworzoną listę. Listy `L1` i `L2` przestają istnieć (można więc wykorzystać ich węzły do zbudowania listy `L3`). Efektywne (pod względem złożoności czasowej) rozwiązanie doczepi po prostu jedną listę do drugiej.

## Zadanie **AL4.2.** (maks. 5 punktów)

To samo co w zadaniu AL4.1, ale tym razem lista dowiązaniowa dwukierunkowa, cykliczna, z wartownikiem.
