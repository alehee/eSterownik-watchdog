# eSterownik Watchdog

eSterownik Watchdog to worker/aplikacja monitorująca pracę kotła obsługiwanego przez sterownik eSterownik/eCoal. W interwałach łączy się ze sterownikiem, odczytuje temperaturę kotła i spalin, a następnie porównuje je z skonfigurowanymi zakresami.

Gdy stan kotła się zmieni lub wystąpi problem z komunikacją, aplikacja może wysłać powiadomienie przez dedykowany serwis. W aktualnej wersji projektu wykorzystuję: [ntfy.sh](https://ntfy.sh/).

## English Overview

eSterownik Watchdog is a Java background worker for furnaces connected to an eSterownik/eCoal controller. It periodically reads the furnace and exhaust temperatures, compares them with configured limits, and sends ntfy.sh notifications when a temperature range is exceeded or communication with the controller fails. It can run continuously on a PC or home server and optionally sends a heartbeat reading after every check.

## Wymagania

- Java JDK 25
- Apache Maven
- Sterownik eSterownik/eCoal dostępny w sieci oraz dane logowania
- Temat do powiadomień w [ntfy.sh](https://ntfy.sh/) (dla publicznego tematu konto nie jest wymagane)
- Aplikacja _ntfy_ na telefonie lub dostęp do _ntfy.sh_ w przeglądarce

### Zgodność

Aplikacja została przygotowana z pomocą konfiguracji:

- Typ urządzenia eCoal
- eCoal.pl V3.5
- Wersja oprogramowania `1.1.30.11`

Kompatybilność z innymi wersjami eCoal/eSterownik nie została sprawdzona.

## Konfiguracja

### Przygotowanie tematu ntfy.sh

Aby utworzyć kanał komunikacji, wybierz nazwę tematu i wpisz ją jako `NTFY_TOPIC` w pliku `watchdog/.env`. Więcej informacji znajduje się w [dokumentacji ntfy.sh](https://docs.ntfy.sh/).

Aby otrzymywać powiadomienia na telefon, zainstaluj aplikację ntfy i zasubskrybuj wybrany temat. Aby dodatkowo wysyłać odczyt temperatur przy każdym sprawdzeniu (lub po prostu przetestować poprawne wysyłanie powiadomień z aplikacji), ustaw `NOTIFY_HEARTBEAT_ENABLED=true`.

> Aplikacja _ntfy.sh_ na telefon ma swoje problemy. Zdarzało się, że nie otrzymywałem powiadomień mimo że serwis _ntfy_ je zapisywał. Przykładowy temat na [Reddit](https://www.reddit.com/r/selfhosted/comments/1thcpzx/ntfy_and_iphone_no_push_notifications/) jak można sobie z tym poradzić. Nie wykluczam użycia [Pushover](https://pushover.net/) w przyszłości jako alternatywy do _ntfy.sh_

### Zmienne środowiskowe

Skopiuj przykładowy plik [watchdog/.env.example](watchdog/.env.example) do `watchdog/.env`.

Uzupełnij wartości w `watchdog/.env`:

| Zmienna                                                  | Wymagana | Opis                                                                                               |
| -------------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------- |
| `INTERVAL_MINUTES`                                       | Tak      | Odstęp między odczytami w minutach, np. `5`.                                                       |
| `LANGUAGE`                                               | Nie      | `PL` lub `EN`; przykładowy `.env` ustawia `PL`, brak zmiennej oznacza `EN`.                        |
| `FURNACE_IP`                                             | Tak      | Adres IP lub nazwa hosta sterownika, bez `http://`.                                                |
| `FURNACE_USERNAME`                                       | Tak      | Nazwa użytkownika sterownika.                                                                      |
| `FURNACE_PASSWORD`                                       | Tak      | Hasło użytkownika sterownika.                                                                      |
| `FURNACE_TEMP_LOW` / `FURNACE_TEMP_HIGH`                 | Nie      | Dolna i górna granica temperatury kotła.                                                           |
| `FURNACE_EXHAUST_TEMP_LOW` / `FURNACE_EXHAUST_TEMP_HIGH` | Nie      | Dolna i górna granica temperatury spalin.                                                          |
| `NOTIFY_HEARTBEAT_ENABLED`                               | Nie      | `true`, aby wysyłać odczyt temperatur przy każdym sprawdzeniu; domyślnie `false`.                  |
| `NTFY_TOPIC`                                             | Nie      | Nazwa tematu ntfy.sh, na który aplikacja publikuje powiadomienia. Pusta wartość wyłącza wysyłanie. |

Każda granica temperatury jest niezależna - możesz podać tylko dolną albo tylko górną. Nieuzupełnione granice nie ograniczają pomiaru.

## Budowanie i uruchamianie

Maven buduje samodzielny plik JAR wraz z wymaganymi bibliotekami.

Z poziomu głównego katalogu repozytorium:

```powershell
cd watchdog
mvn clean package
java -jar target/watchdog-1.0.0-jar-with-dependencies.jar
```

## Automatyczne uruchamianie

Po zbudowaniu pliku _.jar_ na komputerze lub serwerze domowym można skonfigurować serwis uruchamiający aplikację, która działa w tle.

- Linux: [systemd](https://dev.to/edgaras/creating-and-managing-custom-systemd-services-on-ubuntu-dkh)
- Windows: **Services** wraz z [nssm](https://nssm.cc/usage) lub **Harmonogram zadań**

Worker może działać w tle podczas codziennego korzystania z komputera lub, jeśli jest taka możliwość, na osobnym serwerze domowym/starym komputerze. Umożliwia to stałe trzymanie ręki na pulsie jeśli chodzi o temperatury pieca.

## Logi

Logi są wypisywane w konsoli. Ostrzeżenia i błędy są dodatkowo zapisywane w `watchdog/logs/`; pliki dzienne są przechowywane przez 7 dni.
