# Menedżer flag funkcjonalności

Słownik pojęć aplikacji. Zakres projektu i powiązanie z laboratoriami opisuje [THEME.md](THEME.md).

## Pojęcia

**Project, projekt**: Aplikacja lub produkt, którego flagi są zarządzane wspólnie. Każda flaga należy do jednego projektu.

**FeatureFlag, flaga funkcjonalności**: Nazwany przełącznik opisujący włączenie lub wyłączenie konkretnej funkcjonalności w projekcie. Ma jednego właściciela odpowiedzialnego za jej utrzymanie.
_Unikaj_: Feature jako nazwa encji, ponieważ funkcjonalność i sterująca nią flaga to różne pojęcia.

**User, użytkownik**: Osoba korzystająca z panelu zarządzania flagami. Może być właścicielem flag lub administratorem.
_Unikaj_: Utożsamiania użytkownika panelu z odbiorcą funkcjonalności w zewnętrznej aplikacji.

**Owner, właściciel flagi**: Użytkownik odpowiedzialny za utrzymanie konkretnej flagi. Własność dotyczy flagi, a nie całego projektu.

**Administrator**: Użytkownik nadzorujący projekty i flagi wszystkich właścicieli.

**FlagPurpose, przeznaczenie flagi**: Klasyfikacja powodu użycia flagi. `RELEASE` oznacza wprowadzanie nowej funkcjonalności, a `OPERATIONAL` sterowanie działaniem istniejącej funkcjonalności.

**Key, klucz flagi**: Czytelna nazwa techniczna flagi, np. `new-checkout`. Jest unikalna w obrębie projektu.

**Review date, termin przeglądu**: Opcjonalna data sprawdzenia, czy flaga nadal jest potrzebna. Samo nadejście tej daty nie zmienia stanu flagi.
