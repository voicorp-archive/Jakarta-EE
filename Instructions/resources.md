# Materiały do zajęć na GitLabie PG

[Narzędzia i Aplikacje Jakarta EE](https://git.pg.edu.pl/jakarta-ee) to publiczna grupa na GitLabie Politechniki Gdańskiej. Jej opis wskazuje, że zawiera materiały do tego przedmiotu.

Stan sprawdzony: 3 października 2026 r.

## Repozytoria

| Repozytorium | Zawartość i zastosowanie |
| --- | --- |
| [Learning Materials](https://git.pg.edu.pl/jakarta-ee/learning-materials) | Materiały wykładowe w Markdown. [Spis tematów](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/Narz%C4%99dzia%20i%20Aplikacje%20Jakarta%20EE.md) prowadzi m.in. do Servlet, CDI, JPA, JSF, REST, EJB, bezpieczeństwa i Bean Validation. Numeracja tematów wykładu różni się od numeracji naszych laboratoriów. |
| [Simple RPG](https://git.pg.edu.pl/jakarta-ee/simple-rpg) | Przykładowa aplikacja rozwijana etapami na osobnych gałęziach. [README](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/blob/master/README.md) opisuje gałęzie `jakarta-ee-servlet`, `jakarta-ee-cdi` i `jakarta-ee-jsf`. Wymagania i uruchomienie opisuje README modułu na wybranej gałęzi. |
| [Simple RPG Legacy](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy) | Starszy zestaw przykładów, obejmujący także REST, JPA, EJB i bezpieczeństwo. [README](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/blob/master/README.md) podaje Java 17 i Jakarta EE 10. Nazwy gałęzi w tabeli README są skrócone, dlatego poniższe odnośniki używają nazw sprawdzonych w repozytorium. |

## Powiązanie z naszymi laboratoriami

Poniższa tabela wskazuje materiały pomocnicze według tematu. Nie jest listą wymagań ani gotowych rozwiązań zadań.

| Instrukcja lokalna | Temat | Przykładowe gałęzie |
| --- | --- | --- |
| [1.md](1.md) | Servlet | Simple RPG: [jakarta-ee-servlet](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-servlet) |
| [2.md](2.md) | CDI i podstawy JPA | Simple RPG: [jakarta-ee-cdi](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-cdi). Legacy: [jakartaee-jpa](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/tree/jakartaee-jpa) jako dodatkowy przykład JPA. |
| [3.md](3.md) | JSF | Simple RPG: [jakarta-ee-jsf](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jsf) |
| [4.md](4.md) | REST | Legacy: [jakartaee-jax-rs](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/tree/jakartaee-jax-rs) |
| [5.md](5.md) | JPA i relacje encji | Legacy: [jakartaee-jpa](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/tree/jakartaee-jpa) i [jakartaee-jpa-2](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/tree/jakartaee-jpa-2) |

Gałęzie przykładów rozwijają aplikację stopniowo. `master` zawiera informacje ogólne, więc kod należy przeglądać na gałęzi odpowiadającej tematowi. Taki sposób organizacji opisuje [README Simple RPG](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/blob/master/README.md).

Przed uruchomieniem sprawdź wymagania konkretnego przykładu. Na przykład [README modułu Simple RPG EE](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/blob/jakarta-ee-servlet/simple-rpg-ee/README.md) wskazuje JDK 25, Jakarta EE 11, Maven 3.8 i uruchomienie przez `mvn liberty:run`.

## Aktualność instrukcji

Zakres zadań i punktację opisują lokalne instrukcje `0.md` do `8.md`. Materiały z GitLaba pomagają zrozumieć implementację, ale same nie potwierdzają aktualnych wymagań zaliczenia. Daty zmian repozytoriów również tego nie rozstrzygają.

Zgodnie z informacją dotyczącą tego zestawu instrukcji [6.md](6.md), [7.md](7.md) i [8.md](8.md) nie zostały jeszcze zaktualizowane i są w większości nieaktualne. Część tematów może pokrywać się z nowymi instrukcjami. Przykłady Legacy i materiały wykładowe nie zastępują aktualizacji tych zadań przez prowadzącego.
