# Jakarta Enterprise Beans

Source: `07 Jakarta Enterprise Beans.pdf` (23 slides).

Extraction note: Original Polish wording, code, URLs, and source typos are preserved. Slide numbers follow the PDF pages. Repeated page-number footers are omitted; diagrams and layouts that need visual context are retained as images. Examples reflect the source slides and have not been updated.

## Slide 1: Jakarta Enterprise Beans

Narzędzia i Aplikacje Jakarta EE

Jakarta Enterprise Beans

Michał Wójcik

## Slide 2: Specyfikacja Jakarta Enterprise Beans

Jakarta Enterprise Beans - dawniej Enterprise Java Beans (EJB):

- beany zarządzane przez kontener serwera aplikacji,
- kontener udostępnia programiście dodatkowe usługi jak zarządzanie transakcjami, bezpieczeństwem, itd,
- potrafi równoważyć obciążenie na kilka serwerów aplikacji (skalowalność),
- klientem dla EJB może być wiele typów aplikacji (nie tylko moduł war),
- bardzo dobrze nadają się do dużych aplikacji rozproszonych,
- dzięki uproszczonemu tworzeniu i wdrażaniu EJB dobrze wspomagają tworzenie mniejszych aplikacji.

## Slide 3: Rodzaje EJB

Rodzaje EJB:

- sesyjne - wykonują określone zadania dla klienta (mogą implementować usługi sieciowe):
  - bezstanowe,
  - stanowe,
  - singleton;
- sterowane komunikatami (message-driven) - dają możliwość "luźnego" łączenia komponentów aplikacji.

## Slide 4: Interfejsy EJB

Sesyjne EJB mogą udostępniać dwa rodzaje interfejsów:

- lokalny:
  - może być spakowany w module EJB, jak i w module webowym,
  - klienty muszą działać w tej samej maszynie wirtualnej co serwer,
  - mogą z nich korzystać aplikacje webowe i inne EJB,
  - ich położenie nie jest przezroczyste dla klienta;
- zdalny:
  - muszą być spakowane w module EJB,
  - klienty mogą działać w innej maszynie wirtualnej niż EJB,
  - mogą z nich korzystać aplikacje webowe, inne EJB, oddzielne aplikacje klienckie,
  - ich położenie jest przezroczyste dla klienta.

## Slide 5: Interfejsy EJB – różnice

Pisząc aplikację wykorzystującą interfejsy zdalne, należy pamiętać o kilku ważnych aspektach:

- argumenty i rezultaty metod EJB muszą być serializowalne,
- nie jest możliwe przekazywanie z warstwy EJB obiektów encyjnych, których pola są pobierane z opóźnieniem (tzw. lazy fetch):
  - można wymusić stosowanie natychmiastowego pobierania wszystkich pól,
  - można udostępnić zestaw funkcji pozwalających na pobieranie dodatkowych danych z opóźnieniem;
- może być wymagane spakowanie definicji interfejsów EJB i klas encyjnych zarówno z modułem EJB jak i z wykorzystującymi go modułami webowymi lub klienckimi:
  - można wyłączyć te elementy do oddzielnego archiwum JAR.

## Slide 6: Tworzenie EJB

Implementacja EJB składa się z:

- klasy implementujące funkcjonalność EJB,
- opcjonalne interfejsy biznesowe:
  - remote - dla dostępu zdalnego do EJB,
  - local - dla dostępu lokalnego do EJB;
- inne klasy, z których korzystają EJB,
- opcjonalne deskryptory opisujące EJB:
  - deskryptor standardowy - `ejb-jar.xml`,
  - deskryptor zależny od serwera, np.: `jboss-ejb3.xml`.

## Slide 7: Sesyjne EJB

Klasa beana:

- musi posiadać odpowiednią adnotację (`@Stateless`, `@Statefull`, `@Singleton`),
- musi być publiczna i nie może być abstrakcyjna ani finalna,
- musi implementować metody biznesowe,
- musi mieć publiczny, bezparametrowy konstruktor,
- nie może definiować metody `finalize()`,
- może posiadać metody asynchroniczne (`@Asynchronous`),
- nazwy metod nie mogą zaczynać się od prefiksu `ejb`.

## Slide 8: Sesyjne EJB - cyk życia

Możliwość definiowania metod wywoływanych na określonych etapach cyklu życia EJB poprzez odpowiednie adnotacje na
metodach o sygnaturze `void ...()`:

- `@PostConstruct` - wywołana po wstrzyknięciu zależności,
- `@PreDestroy` - wywołana przed usunięcie beana przez kontener,
- `@PrePassivate` - wywołana przed „zatrzymaniem” beana stanowego,
- `@PostActivate` - wywołana po aktywowaniu „zatrzymanego” beana stanowego.

## Slide 9: Cykl życia bezstanowego sesyjnego EJB

Does not exist
Ready

dependency injection
@PostConstruct
@PreDestroy

![Source slide 9: Cykl życia bezstanowego sesyjnego EJB](assets/7/slide-9.png)

## Slide 10: Cykl życia sesyjnego singletona EJB

Does not exist
Ready

dependency injection
@PostConstruct
@PreDestroy

![Source slide 10: Cykl życia sesyjnego singletona EJB](assets/7/slide-10.png)

## Slide 11: Cykl życia stanowego sesyjnego EJB

Does not exist
Ready
Passive

dependency injection
@PostConstruct
@Remove
@PreDestroy

@PrePassivate
@PostActivate

![Source slide 11: Cykl życia stanowego sesyjnego EJB](assets/7/slide-11.png)

## Slide 12: Sesyjne EJB - bez interfjesu

Bezstanowy sesyjny bean EJB niedostępny przez interfejs (no-interface view):

```java
@Stateless
public class LibraryService {
    // ...
}
```

```java
@ViewScoped
@Named
public class BookView {

    @EJB
    private LibraryService service;

}
```

## Slide 13: Sesyjne EJB - interfejs lokalny

Interfejs lokalny:

```java
@Local
public interface LibraryLocal {
  // ...
}
```

Bezstanowy sesyjny bean EJB dostępny przez lokalny interfejs:

```java
@Stateless
public class LibraryService implements LibraryLocal {
  // ...
}
```

```java
@ViewScoped
@Named
public class BookView {

    @EJB
    private LibraryLocal service;

}
```

## Slide 14: Sesyjne EJB - interfejs lokalny cd

Interfejs:

```java
public interface LibraryLocal {
  // ...
}
```

Bezstanowy sesyjny bean EJB dostępny przez lokalny interfejs:

```java
@Local(LibraryLocal.class)
@Stateless
public class LibraryService implements LibraryLocal {
  // ...
}
```

```java
@ViewScoped
@Named
public class BookView {

    @EJB
    private LibraryLocal service;

}
```

## Slide 15: Sesyjne EJB - bez interfejsu

Bezstanowy sesyjny bean EJB nie dostępny przez interfejs:

```java
@LocalBean
@Stateless
public class LibraryService {
    // ...
}
```

```java
@ViewScoped
@Named
public class BookView {

    @EJB
    private LibraryService service;

}
```

## Slide 16: Sesyjne EJB - interfejs zdalny

Interfejs zdalny:

```java
@Remote
public interface LibraryRemote {
    // ...
}
```

Bezstanowy sesyjny bean EJB dostępny przez zdalny interfejs oraz lokalnie bez interfejsu:

```java
@Stateless
@LocalBean
public class LibraryService implements LibraryRemote {
    // ...
}
```

```java
@ViewScoped
@Named
public class BookView {

    @EJB
    private LibraryService service;

}
```

## Slide 17: Sesyjne EJB - interfejs zdalny cd

Interfejs zdalny:

```java
@Remote
public interface LibraryRemote {
    // ...
}
```

Bezstanowy sesyjny bean EJB dostępny przez zdalny interfejs:

```java
@Stateless
public class LibraryService implements LibraryRemote {
    // ...
}
```

```java
@ViewScoped
@Named
public class BookView {

    @EJB(lookup = "java:global/library-ear/library-ejb/LibraryService!pl.LibraryRemote")
    private LibraryRemote service;

}
```

## Slide 18: Wyszukiwanie przez JNDI

Gdy wstrzykiwanie nie jest możliwe:

```java
LibraryRemote service = InitialContext
        .doLookup("java:global/library-ear/library-ejb/LibraryService!pl.LibraryRemote");
```

Adresy JNDI - Java Naming and Directory Interface - usługa katalogowa pozwalający klientom na wyszukiwanie obiektów za
pomocą nazw:

- `java:global` - wyszukiwanie zdalnych beanów:
  - `java:global[/application name]/module name/enterprise bean name[!interface name]`;
- `java:module` - wyszukiwanie beanów w tym samym module:
  - `java:module/enterprise bean name[!interface name]`;
- `java:app` - wyszukiwanie beanów w tej samej aplikacji:
  - `java:app[/module name]/enterprise bean name[!interface name]`.

## Slide 19: Sesyjne EJB - singleton

Po prostu singleton:

```java
@Singleton
public class BookSingleton {
    // ...
}
```

```java
@ViewScoped
@Named
public class BookView {

    @EJB
    private BookSingleton singleton;

}
```

Singleton uruchamiany automatycznie z aplikacją:

```java
@Singleton
@Startup
public class InitBooks {

}
```

## Slide 20: Sesyjne EJB - singleton - zależności

Zależności pomiędzy singletonami:

```java
@Singleton
@Startup
public class InitUsers {

}
```

```java
@Singleton
@Startup
@DependsOn("InitUsers")
public class InitBooks {

}
```

## Slide 21: Singleton - synchronizacja

Singleton a wątki:

- singleton w EJB został zaprojektowany z myślą o dostępie wielowątkowym,
- dwa tryby zarządzania synchronizacja, ustawiane za pomocą `@ConcurrencyManagement`:
  - kontener (adnotacja `@Lock`),
  - bean (`synchronized`);
- kontener pozwala na dwa rodzaje synchronizacji:
  - `LockType.WRITE` - wykluczający dostęp do metod instancji,
  - `LockType.READ` - współdzielony dostęp do metod instancji;
- domyślnie synchronizacja jest realizowana przez kontener (`@Lock(LockType.WRITE)` na każdej metodzie)).

## Slide 22: Singleton - synchronizacja - przykład

Przykład synchronizacji:

```java
@Singleton
@ConcurrencyManagement(ConcurrencyManagementType.CONTAINER)
public class LibrarySingleton {

    @Lock(LockType.WRITE)
    public void allowSingle() {

    }

    @Lock(LockType.READ)
    public void allowMany() {

    }

}
```

## Slide 23: Pomocne źródła

Specyfikacja:

- https://jakarta.ee/specifications/enterprise-beans/4.0/jakarta-enterprise-beans-spec-core-4.0

Uzupełnienie informacji:

- https://eclipse-ee4j.github.io/jakartaee-tutorial/#enterprise-beans
- https://www.baeldung.com/ejb-intro
- https://www.baeldung.com/wildfly-ejb-jndi
- https://www.baeldung.com/ejb-session-beans
