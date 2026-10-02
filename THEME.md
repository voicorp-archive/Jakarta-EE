# Temat projektu: menedżer flag funkcjonalności

## Cel aplikacji

Aplikacja służy do zarządzania flagami funkcjonalności przypisanymi do projektów. W panelu można przeglądać flagi, dodawać je, edytować, włączać, wyłączać i usuwać. Przykładem jest flaga `new-checkout` określająca stan nowego procesu zamówienia w projekcie „Sklep internetowy”.

Podstawowym zakresem jest zarządzanie definicjami flag i ich stanem. Integracja z zewnętrzną aplikacją, która rzeczywiście odczytuje flagę i zmienia swoje działanie, pozostaje opcjonalnym rozszerzeniem po wykonaniu laboratoriów.

Ten dokument opisuje przyjęty temat i decyzje projektowe. [CONTEXT.md](CONTEXT.md) definiuje nazwy używane w modelu, kodzie i interfejsie. Wymagania i punktację poszczególnych etapów określają pliki w [Instructions](Instructions/0.md). W razie rozbieżności dostosowujemy założenia projektu do aktualnej instrukcji laboratoryjnej.

## Model danych

| Rola w instrukcjach | Encja projektu | Podstawowe pola i proponowane typy Java |
| --- | --- | --- |
| Kategoria | `Project` | `name: String`, `description: String`, `createdOn: LocalDate`, `archived: boolean` |
| Element | `FeatureFlag` | `key: String`, `description: String`, `enabled: boolean`, `purpose: FlagPurpose`, `reviewOn: LocalDate` |
| Użytkownik | `User` | `login: String`, `displayName: String`, `registeredOn: LocalDate`, `role: UserRole` |

Każda encja ma dodatkowo identyfikator `UUID`. Identyfikatory oraz pola związków nie są wliczane do minimum trzech pól wymaganego w [laboratorium 0](Instructions/0.md). Każda encja powyżej ma co najmniej trzy pola o co najmniej trzech różnych typach. Model zawiera zarówno daty, jak i typy wyliczeniowe.

Przyjmujemy `UserRole` o wartościach `ADMIN` i `USER`. Znaczenie wartości `FlagPurpose` opisuje słownik.

Docelowe związki odpowiadają układowi z instrukcji:

```mermaid
erDiagram
    Project ||--o{ FeatureFlag : contains
    User ||--o{ FeatureFlag : owns
```

Projekt i użytkownik mogą mieć wiele flag albo nie mieć żadnej. Każda flaga należy do dokładnie jednego projektu i jednego właściciela. Projekt jest wspólną kategorią, a nie prywatną przestrzenią konkretnego użytkownika.

## Zachowanie flag i projektów

`enabled` jest jedynym stanem przełącznika. `purpose` opisuje przeznaczenie flagi, a `reviewOn` jest opcjonalnym terminem jej przeglądu. Termin przeglądu i oznaczenie projektu jako archiwalnego są informacjami organizacyjnymi; ich ustawienie nie zmienia automatycznie stanów flag.

Klucz flagi jest wymagany i unikalny w obrębie projektu. Dwa różne projekty mogą mieć flagę o tym samym kluczu. Nazwy kluczy zapisujemy małymi literami, z cyframi i myślnikami, np. `new-checkout`. Szczegóły walidacji wdrażamy na etapie, który jej wymaga.

Usunięcie projektu usuwa również wszystkie należące do niego flagi, niezależnie od ich właścicieli, zgodnie z wymaganiami usuwania kategorii wraz z elementami. Użytkownicy pozostają w systemie.

Formularz JSF pozwala wskazać projekt flagi zgodnie z [laboratorium 3](Instructions/3.md). W REST projekt wynika ze ścieżki zasobu, np. `/projects/{projectId}/flags/{flagId}`, i nie jest wybierany w treści żądania, zgodnie z [laboratorium 4](Instructions/4.md).

## Własność i uprawnienia

Właściciel flagi to osoba zarządzająca jej definicją i stanem. Osoby, którym zewnętrzna aplikacja pokazuje daną funkcjonalność, nie są częścią tego modelu.

Poniższe zasady są przyjętym kierunkiem na etap zabezpieczeń. Pasują do obecnych, archiwalnych wersji [laboratorium 6](Instructions/6.md) i [laboratorium 7](Instructions/7.md); potwierdzimy je po otrzymaniu nowych instrukcji.

| Operacja | Zwykły użytkownik | Administrator |
| --- | --- | --- |
| Przeglądanie projektów | Wszystkie projekty | Wszystkie projekty |
| Tworzenie, edycja i usuwanie projektów | Brak dostępu | Dozwolone |
| Przeglądanie, edycja i usuwanie flag | Własne flagi | Flagi wszystkich właścicieli |
| Dodawanie flag | Do istniejącego projektu, z przypisaniem siebie jako właściciela | Do istniejącego projektu, domyślnie z przypisaniem siebie jako właściciela |

Po wprowadzeniu uwierzytelniania właściciela nowej flagi ustala logika biznesowa na podstawie zalogowanego użytkownika. Pole właściciela nie jest dowolnie ustawiane przez klienta. Dostęp do cudzej flagi przez bezpośredni adres podlega tym samym regułom co dostęp przez listę.

Rejestracja, jeśli będzie wymagana w nowej instrukcji, tworzy konto z rolą `USER`. Nie umożliwia samodzielnego uzyskania roli administratora.

Wspólne zarządzanie jedną flagą przez wielu zwykłych użytkowników pozostaje poza podstawowym zakresem. Administrator zapewnia nadzór nad flagami różnych właścicieli.

## Rozwój na kolejnych laboratoriach

| Etap | Zastosowanie w projekcie |
| --- | --- |
| [0](Instructions/0.md) | Klasy `Project`, `FeatureFlag`, `User`, daty, enumy i początkowe związki. |
| [1](Instructions/1.md) | Użytkownicy i avatary obsługiwane przez servlety. Co najmniej czterech użytkowników testowych. |
| [2](Instructions/2.md) | CDI, H2 w pliku i JPA. Jednokierunkowy związek projektu z flagą; powiązanie flagi z użytkownikiem jest na tym etapie pomijane w odwzorowaniu trwałości. |
| [3](Instructions/3.md) | Panel JSF: projekty, listy flag, szczegóły i formularze flag. Listę flag projektu pobieramy osobnym zapytaniem. |
| [4](Instructions/4.md) | REST dla projektów i flag, z adresami flag zagnieżdżonymi pod projektem. |
| [5](Instructions/5.md) | Dwukierunkowe związki, usuwanie flag wraz z projektem i powiązanie flag z właścicielami. Lista flag jest pobierana przez projekt. |
| [6](Instructions/6.md), wersja archiwalna | Możliwy etap EJB, rejestracji i zabezpieczeń według właściciela. |
| [7](Instructions/7.md), wersja archiwalna | Możliwy etap logowania w JSF, dwóch języków, AJAX i rejestrowania zmian flag. Czat byłby osobnym widokiem komunikacji między użytkownikami panelu. |
| [8](Instructions/8.md), wersja archiwalna | Możliwy etap wersjonowania flag, dat utworzenia i aktualizacji, filtrowania i walidacji. |

W laboratoriach 1-5 nie wdrażamy przedwcześnie zabezpieczeń z archiwalnego laboratorium 6. Etapy 2-4 świadomie pomijają powiązanie elementu z użytkownikiem zgodnie z ich instrukcjami. Docelowy model jest punktem odniesienia, a implementacja powstaje w kolejności wymaganej przez zajęcia.

Instrukcje 6-8 są w większości nieaktualne. Opisane wyżej możliwości pomagają zachować spójność tematu, ale nie stanowią potwierdzonych wymagań przyszłych laboratoriów. [Materiały na GitLabie PG](Instructions/resources.md) służą jako przykłady implementacji.

## Przykładowy scenariusz

Administrator tworzy projekty „Sklep internetowy” i „Panel klienta”. Dane testowe zawierają administratora oraz Alicję, Bartka i Celinę, co daje czterech użytkowników wymaganych w laboratorium 1.

Alicja ma flagę `new-checkout`, a Bartek flagę `product-search` w projekcie „Sklep internetowy”. W projekcie „Panel klienta” Alicja ma flagę `new-profile`, a Celina flagę `new-dashboard`. Ten zestaw pokazuje, że jeden projekt może zawierać flagi różnych właścicieli, a jeden właściciel może mieć flagi w różnych projektach.

Po wdrożeniu zabezpieczeń Alicja widzi oba projekty i swoje flagi. Administrator widzi wszystkie flagi. Wyłączenie `new-checkout` zmienia jej zapisany stan, a usunięcie projektu „Sklep internetowy” usuwa również flagi Alicji i Bartka z tego projektu.

Jeśli nowa instrukcja zachowa wymaganie optimistic locking, przykład konfliktu to równoczesna edycja tej samej flagi przez właściciela i administratora. Użytkownik otrzymuje informację o konflikcie oraz dostęp do swojej niezapisanej wersji i aktualnych danych.

## Granice podstawowego zakresu

Podstawowy projekt obejmuje projekty, flagi Boolean, właścicieli oraz funkcje wymagane przez kolejne laboratoria. Środowiska `dev` i `prod`, reguły targetowania, procentowe wdrożenia, SDK oraz integracje z zewnętrznymi aplikacjami są osobnymi rozszerzeniami. Nie są potrzebne do spójnego zrealizowania przyjętego tematu.
