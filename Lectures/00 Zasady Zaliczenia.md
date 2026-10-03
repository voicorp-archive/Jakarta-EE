# Zasady Zaliczenia

Source: `00 Zasady Zaliczenia.pdf` (10 slides).

> Extracted from the original lecture PDF. Polish wording, code, dates, versions, and source typos are preserved. Repeated page-number footers are omitted. Slide numbers follow PDF pages. Diagrams that need their original layout are included as images.

## Slide 1

Narzędzia i Aplikacje Jakarta EE

Zasady Zaliczenia

Michał Wójcik

## Slide 2: Informacje ogólne

Ogólne:

- strona przedmiotu: https://enauczanie.pg.edu.pl/2025/course/view.php?id=5874,
- strona jest na bieżąco aktualizowana,
- należy zapisać się na kurs i wybrać grupę laboratoryjną (zgodnie z podziałem na grupy dziekańskie),
- punktacja i oceny będą umieszczane w dzienniku,
- komunikaty będą umieszczane na forum Ogłoszenia,
- pytania można zadawać na forum Pytania,
- przykłady w systemie GitLab: https://git.pg.edu.pl/jakarta-ee.

## Slide 3: Zasady zaliczenia - próg punktowy

Zasady zaliczenia:

- należy zdobyć przynajmniej 50% punktów zarówno z wykładu, jak i laboratorium.

## Slide 4: Zasady zaliczenia - wykład

Wykład:

- wykład kończy się egzaminem i egzaminem poprawkowym:
  - 2026-12-18 13:15 (piątek),
  - 2027-01-08 13:15 (piątek),
- zaliczenie w terminie zerowym poprzez zaliczenie każdego z dwóch kolokwiów na przynajmniej 50%:
  - 2026-10-30 13:15 (piątek),
  - 2026-12-04 13:15 (piątek);
- forma kolokwiów: 5 pytań otwartych, 45 minut, za każde zadanie można uzyskać 5 punktów,
- forma egzaminu: 10 pytań otwartych, 90 minut, za każde zadanie można uzyskać 5 punktów,
- za poważne błędy rzeczowe liczba otrzymanych punktów za odpowiedź na pytanie ulega zmniejszeniu,
- każda odpowiedź napisana nieczytelnie będzie traktowana jako błędna,

## Slide 5: Wykład - organizacja

Wykład:

- w przypadku zajęć zdalnych wykład na platformie Microsoft Teams,
- ostatni wykład: 2026-12-04 (piątek),
- brak kartkówek,
- ewentualne listy obecności związane z wytycznymi uczelni (np.: kolejne zagrożenie epidemiologiczne),
- możliwe punkty za aktywność.

## Slide 6: Zasady zaliczenia - laboratorium

Laboratorium:

- zadania laboratoryjne są realizowane indywidualnie,
- instrukcje będą dostępne na stronie przedmiotu,
- wszystkie zadania są punktowane:
  - laboratorium 0 – 2 punkty,
  - laboratoria od 1 do 8 – 6 punktów;
- za część laboratoryjną z przedmiotu można uzyskać maksymalnie 50 punktów,
- poza funkcjonalnością opracowanych aplikacji oceniana będzie również poprawność wykorzystania komponentów platformy Jakarta EE, zastosowanie wzorców projektowych oraz jakość i przejrzystość kodu źródłowego,
- w przypadku zadań laboratoryjnych od 1 do 8 można uzyskać maksymalnie 3 punkty za zrealizowanie wszystkich funkcjonalności,
- pozostałe punkty przyznawane są za poprawność zrealizowania każdej z funkcjonalności.

## Slide 7: Laboratorium - organizacja

Laboratorium:

- każde laboratorium musi zostać zaliczone na przynajmniej 20% bazowych punktów,
- niezrealizowane funkcjonalności można oddawać na kolejnych zajęciach, gdzie kara za każdy rozpoczęty tydzień spóźnienia wynosi 20% od bazowej liczby punktów za daną funkcjonalność,
- w przypadku zajęć stacjonarnych rozwiązania nie muszą być prezentowane na komputerach w laboratorium,
- w przypadku zajęć zdalnych rozwiązania mogą być prezentowane na własnych komputerach,
- zadania mogą być przygotowywane w domu oraz na własnych komputerach,
- zakaz korzystania z generatywnego AI w realizacji zadań,
- do spóźnienia nie liczą się tygodnie, w których nie odbyły się zajęcia (np. z powodu dnia wolnego),
- do spóźnienia nie liczą się tygodnie, w których nieobecność jest usprawiedliwiona zwolnieniem lekarskim lub inną poważną sytuacją,
- listy obecności na stronie przedmiotu zgodnie z regulaminem studiów,
- w przypadku zajęć zdalnych, laboratoria na platformie wskazanej przez właściwego prowadzącego,
- rozwiązania zadań muszą być wgrywane w archiwum zip (należy pamiętać o usunięciu katalogu target).

## Slide 8: Przykład punktacji

Zadanie 2 jest warte 6 punktów.

Przypadek 1. Student oddaje w terminie funkcjonalność wartą 1.2 punktu. Dostaje 1.2 punktu do końcowej punktacji i
zalicza zadanie (1.2 >= 0.2 * 6).

Przypadek 2. Student oddaje w terminie funkcjonalność wartą 1 punktu. Dostaje 1 punkt do końcowej punktacji i nie zalicza
zadania (1 < 0.2 * 6).

Przypadek 3. Student oddaje z tygodniowym spóźnieniem funkcjonalność wartą 1.2 punktu. Dostaje 0.96 (0.8 * 1.2)
punktu do końcowej punktacji i zalicza zadanie (1.2 >= 0.2 * 6).

Przypadek 4. Student oddaje z dwutygodniowym spóźnieniem funkcjonalność wartą 1.2 punktu. Dostaje 0.72 (0.6 * 1.2)
punktu do końcowej punktacji i zalicza zadanie (1.2 >= 0.2 * 6).

Przypadek 5. Student oddaje w terminie funkcjonalność wartą 1 punkt i z tygodniowym spóźnieniem funkcjonalność wartą
kolejny 1 punkt. Otrzymuje 1.8 (1 + 1 × 0.8) punktów do końcowej punktacji i zalicza zadanie (1 + 1 >= 0.2 * 6).

## Slide 9: Zadanie laboratoryjne

W ramach Laboratorium 0 należy wybrać temat realizowanej aplikacji i opracować początkowy model danych, który powinien
obejmować przynajmniej 3 klasy biznesowe. Każda klasa powinna posiadać przynajmniej 3 pola (pomijając generowane
identyfikatory i definicje związków) o różnych typach. Należy przynajmniej raz użyć typu daty (lub czasu. Należy przynajmniej
raz użyć typu daty (lub czasu lub daty i czasu) oraz typu wyliczeniowego. Jedna z klas powinna reprezentować informacje o
użytkowniku.

Klasy powinny być połączone następującymi związkami [Klasa 1] 1:N [Klasa 2] N:1 [Klasa Użytkownika]. Zaleca się,
aby klasa 1 reprezentowała kategorię a klasa 2 elementy należące do kategorii i posiadane przez użytkownika.

Wybrany temat nie może się powtarzać w obrębie studentów realizujących przedmiot lub w obrębie studentów należących
do jednego grupy laboratoryjnej. Do decyzji prowadzących laboratorium. Ponadto zarezerwowany jest temat realizowany
jako przykład do wykładu.

## Slide 10: Oceny końcowe

| punkty | ocena |
| --- | --- |
| <50 | 2.0 |
| <60 | 3.0 |
| <70 | 3.5 |
| <80 | 4.0 |
| <90 | 4.5 |
| <=100 | 5.0 |
