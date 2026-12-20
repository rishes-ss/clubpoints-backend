# ClubPoints

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.3-green)
![SvelteKit](https://img.shields.io/badge/Frontend-SvelteKit-orange)
![Spring AI](https://img.shields.io/badge/Spring%20AI-Integrated-green)
![MongoDB](https://img.shields.io/badge/Database-MongoDB-green)
![Azure](https://img.shields.io/badge/Deployment-Azure-blue)
![JaCoCo Coverage](https://img.shields.io/badge/JaCoCo%20Coverage-56%25-yellow)
![JUnit](https://img.shields.io/badge/Tests-34%20passed-brightgreen)

ClubPoints ist eine Webanwendung zur digitalen Verwaltung von Helfereinsätzen und Vereinspunkten in einem Fussballverein.

Die Anwendung ermöglicht Mitgliedern eine transparente Übersicht über ihre Einsätze und Punkte, vereinfacht die Suche nach Ersatzpersonen und unterstützt Administratoren bei der Organisation der Vereinsdienste.

## Projektlinks

| Ressource | Link |
|---|---|
| Live-Anwendung | [ClubPoints](https://clubpoints-frontend-g7acc9e2hcf7ckcm.italynorth-01.azurewebsites.net/) |
| Backend API | [Azure Backend](https://clubpoints-backend-cndhh5d2h7gpa3gh.italynorth-01.azurewebsites.net/) |
| Frontend Repository | [GitHub Frontend](https://github.com/rishes-ss/clubpoints-frontend) |
| Backend Repository | [GitHub Backend](https://github.com/rishes-ss/clubpoints-backend) |
| Projektmanagement | [GitHub Project](https://github.com/users/rishes-ss/projects/2) |
| Backend CI/CD | [GitHub Actions](https://github.com/rishes-ss/clubpoints-backend/actions) |
| Frontend CI/CD | [GitHub Actions](https://github.com/rishes-ss/clubpoints-frontend/actions) |
| Postman Collection | [API Collection](doc/postman/) |

# Inhaltsverzeichnis

- [Einleitung](#einleitung)
- [Boards](#boards)
  - [Explore-Board](#explore-board)
  - [Create-Board](#create-board)
  - [Evaluate-Board](#evaluate-board)
  - [Diskussion Feedback Pitch](#diskussion-feedback-pitch)
- [Anforderungen](#anforderungen)
  - [Use-Case Diagramm](#use-case-diagramm)
  - [Fachliches Datenmodell](#fachliches-datenmodell)
  - [Zustandsdiagramm](#zustandsdiagramm)
  - [UI-Mockup](#ui-mockup)
- [Implementation](#implementation)
  - [Systemarchitektur](#systemarchitektur)
  - [Technologien](#technologien)
  - [Backend](#backend)
  - [Frontend](#frontend)
  - [Authentifizierung und Autorisierung](#authentifizierung-und-autorisierung)
  - [REST API](#rest-api)
  - [KI-Funktionen](#ki-funktionen)
  - [Testing](#testing)
  - [Deployment und CI/CD](#deployment-und-cicd)
  - [Projektmanagement](#projektmanagement)
  - [Optionale Anforderungen](#optionale-anforderungen)
- [Fazit](#fazit)
  - [Stand der Implementation](#stand-der-implementation)
  - [Offene Anforderungen](#offene-anforderungen)
  - [Persönliches Fazit](#persönliches-fazit)
- [Referenzen](#referenzen)

# Einleitung

ClubPoints ist eine Webanwendung für einen Fussballverein mit rund 700 Mitgliedern.

Jedes Mitglied muss pro Jahr 20 Punkte durch Helfereinsätze sammeln. Solche Einsätze können beispielsweise Schiedsrichtereinsätze, Foodtruck-Dienste, Hallenturniere oder Auswärtsfahrten sein.

Ein fehlender Punkt entspricht CHF 20.

Die bisherige Organisation und Abrechnung dieser Einsätze stellt insbesondere gegen Ende des Jahres eine administrative Herausforderung dar. Mitglieder haben nicht immer einen vollständigen Überblick über ihre gesammelten Punkte und noch ausstehenden Dienste.

ClubPoints soll diese Prozesse digitalisieren.

Administratoren können Dienste erstellen und Mitgliedern zuweisen. Mitglieder können ihren Punktestand und ihre Einsätze einsehen und sich bei Verhinderung abmelden.

Bei kurzfristigen Absagen können sie über eine Funktion «Ersatz gesucht» andere Mitglieder um eine Übernahme bitten. Zusätzlich unterstützt eine KI-gestützte Empfehlungsfunktion die Mitglieder dabei, geeignete Einsätze zu finden und ihr persönliches Punkteziel zu erreichen.

Das Ziel ist eine zentrale, transparente und benutzerfreundliche Plattform für die Organisation von Vereinsdiensten.

# Boards

## Explore-Board

### TRENDS & TECHNOLOGIE

- Digitalisierung der Vereinsorganisation
- Webbasierte Vereinsverwaltung
- Automatische Benachrichtigungen
- Digitale Verwaltung von Helfereinsätzen
- Übersicht über persönliche Punktestände
- Self-Service für Vereinsmitglieder

### POTENTIELLE PARTNER & WETTBEWERB

- Fussballvereine
- Andere Sportvereine mit Helfersystemen
- Vereinsverwaltungssoftware
- Veranstalter von Turnieren und Vereinsanlässen
- Regionale Fussballverbände

Mögliche Partner sind vor allem Vereine, welche ebenfalls Helfereinsätze organisieren müssen. Sie könnten ClubPoints als digitales Verwaltungssystem einsetzen.

### FAKTEN

- Der Verein hat rund 700 Mitglieder.
- Jedes Mitglied muss jährlich 20 Punkte sammeln.
- Ein Punkt entspricht CHF 20.
- Fehlende Punkte werden am Jahresende verrechnet.
- Punkte werden durch Vereinsdienste gesammelt.
- Der Administrator teilt Dienste zu.
- Mitglieder können sich bei Verhinderung abmelden.
- Bei kurzfristiger Absage kann ein Ersatz gesucht werden.
- Mitglieder können anderen Mitgliedern einen Anreiz für die Übernahme anbieten.

### USER

**Mitglieder**

- Fussballspieler und andere Vereinsmitglieder
- Müssen jährlich ihre Punkte sammeln
- Möchten ihre Einsätze und Punkte einfach sehen
- Möchten Einsätze unkompliziert verwalten können

**Administrator**

- Verwaltet Vereinsdienste
- Teilt Mitglieder zu Diensten ein
- Kontrolliert die gesammelten Punkte
- Verwaltet offene und besetzte Einsätze

### POTENZIALFELDER

- Einfachere Verwaltung von Vereinsdiensten
- Transparente Punkteübersicht
- Schnellere Suche nach Ersatzpersonen
- Weniger organisatorischer Aufwand für den Verein
- Bessere Kommunikation zwischen Mitgliedern und Administratoren

### ERKENNTNISSE

- Die Organisation von Helfereinsätzen verursacht viel administrativen Aufwand.
- Mitglieder möchten frühzeitig wissen, wann sie eingeteilt wurden.
- Kurzfristige Absagen sind schwierig zu organisieren.
- Mitglieder möchten jederzeit wissen, wie viele Punkte sie bereits gesammelt haben.
- Eine zentrale Plattform kann Kommunikation und Organisation vereinfachen.

### BEDÜRFNISSE

- Einfache Übersicht über eigene Dienste
- Übersicht über den persönlichen Punktestand
- Einfache Abmeldung bei Verhinderung
- Schnelle Suche nach Ersatz
- Weniger manueller Verwaltungsaufwand
- Klare Kommunikation über neue Einsätze

### TOUCHPOINTS

- Login in die Webanwendung
- Persönliches Dashboard
- Übersicht der Dienste
- Benachrichtigung über eine neue Zuteilung
- Abmeldung von einem Dienst
- Ersatz-gesucht-Funktion
- Übernahme eines offenen Dienstes
- Anzeige des Punktestandes

### WIE KÖNNEN WIR?

Wie können wir die Verwaltung von Helfereinsätzen und Vereinspunkten so digitalisieren, dass Mitglieder ihre Einsätze einfach verwalten können und gleichzeitig der administrative Aufwand für den Verein reduziert wird?

## Create-Board

### IDEEN-BESCHREIBUNG

ClubPoints ist eine Webanwendung, mit der ein Verein Helfereinsätze und die dazugehörigen Punkte zentral verwalten kann. Mitglieder können ihre Einsätze und Punkte einsehen sowie bei Bedarf selbständig Ersatz suchen.

### ADRESSIERTE NUTZER

- Vereinsmitglieder
- Administratoren des Vereins

### ADRESSIERTE BEDÜRFNISSE

- Übersicht über Einsätze
- Übersicht über gesammelte Punkte
- Einfache Organisation von Ersatz
- Automatische Information bei neuen Zuteilungen
- Weniger Verwaltungsaufwand

### PROBLEME

- Hoher manueller Verwaltungsaufwand
- Unübersichtliche Punkteverwaltung
- Schwierige Ersatzsuche bei kurzfristigen Absagen

### IDEENPOTENZIAL

**Mehrwert für Nutzer: 8/10**

🔵🔵🔵🔵🔵🔵🔵🔵⚪️⚪️

Die Anwendung vereinfacht sowohl die Organisation für den Verein als auch die Verwaltung der Einsätze für die Mitglieder.

**Übertragbarkeit: 7/10**

🔵🔵🔵🔵🔵🔵🔵⚪️⚪️⚪️

Das Konzept kann neben Fussballvereinen auch für andere Sportvereine und Organisationen mit Helfereinsätzen verwendet werden.

**Machbarkeit: 3/10**

🔵🔵🔵⚪️⚪️⚪️⚪️⚪️⚪️⚪️

Die grundlegenden Funktionen können mit bekannten Webtechnologien und einer Datenbank umgesetzt werden.

### DAS WOW

Mitglieder können bei einer kurzfristigen Absage direkt innerhalb der Anwendung Ersatz suchen. Andere Mitglieder sehen die Anfrage und können den Einsatz übernehmen.

Im Verlauf der Entwicklung wurde dieses Konzept durch eine personalisierte KI-Empfehlungsfunktion erweitert. Diese hilft Mitgliedern dabei, geeignete zukünftige Einsätze zu finden und ihr jährliches Punkteziel zu erreichen.

### HIGH-LEVEL-KONZEPT

ClubPoints ist wie ein digitaler Einsatzplan kombiniert mit einem persönlichen Punktekonto für Vereinsmitglieder.

### WERTVERSPRECHEN

ClubPoints bietet eine zentrale und einfache Lösung für die Organisation von Vereinsdiensten und macht den aktuellen Punktestand für jedes Mitglied transparent.

## Evaluate-Board

### KANÄLE

Da ClubPoints primär innerhalb eines Vereins genutzt wird:

- Vereinswebsite
- Direkter Link zur Webanwendung
- E-Mail
- Vereins-Newsletter
- WhatsApp-Gruppen
- Interne Kommunikation durch Trainer und Vereinsleitung

### UNFAIRER VORTEIL

- Spezifische Anpassung an das bestehende Punktesystem des Vereins
- Direkte Verbindung von Helfereinsätzen und Punktestand
- Integrierte Ersatz-gesucht-Funktion
- Ausrichtung auf die tatsächlichen Abläufe des Vereins
- Personalisierte KI-Unterstützung

### KPI

Mögliche Messgrössen:

- Anzahl aktiver Nutzer
- Anzahl verwalteter Dienste
- Anzahl erfolgreich vermittelter Ersatzdienste
- Anteil vollständig erfüllter Punktekonten
- Anzahl kurzfristig unbesetzter Dienste
- Zeitaufwand der Administratoren für die Einsatzplanung

### EINNAHMEQUELLEN

ClubPoints ist primär als interne Vereinsanwendung gedacht.

Mögliche Finanzierung:

- Finanzierung über Vereinsbudget
- Mitgliederbeiträge
- Später eventuell Lizenzmodell für andere Vereine

## Diskussion Feedback Pitch

Die ursprüngliche Projektidee konzentrierte sich auf die Digitalisierung der Vereinsdienste, die Verwaltung des Punktesystems sowie die Möglichkeit zur selbständigen Ersatzsuche.

Während der weiteren Entwicklung wurden folgende Schwerpunkte festgelegt:

- Klare Trennung zwischen Administratoren und Mitgliedern
- Transparente Darstellung des persönlichen Punktestandes
- Möglichst einfache Bedienung der Anwendung
- Automatische Prüfung fachlicher Geschäftsregeln
- Zentrale Organisation von Helfereinsätzen
- Selbständige Verwaltung von Ersatzgesuchen

Zusätzlich wurde das ursprüngliche Konzept durch eine KI-gestützte Einsatzempfehlung sowie eine modernisierte Gestaltung des Dashboards erweitert.

Konkretes Feedback aus dem Pitch wurde nicht separat dokumentiert.

# Anforderungen

## Use-Case Diagramm

![Use-Case Diagramm](doc/diagrams/use-case-diagram.png)

Das Use-Case-Diagramm zeigt die zentralen Anwendungsfälle der beiden Benutzerrollen.

Administratoren sind für die Verwaltung und Zuweisung von Einsätzen verantwortlich. Mitglieder können ihre eigenen Einsätze und Punkte verwalten, Ersatzgesuche erstellen und andere Ersatzgesuche übernehmen.

## Fachliches Datenmodell

![ER-Diagramm](doc/diagrams/er-diagram.png)

Das fachliche Datenmodell beschreibt die wichtigsten Entitäten und deren Beziehungen innerhalb von ClubPoints.

Die Anwendung verwendet fünf zentrale fachliche Entitäten:

| Entität | Beschreibung |
|---|---|
| Member | Vereinsmitglied mit Rolle, Team und Punktestand |
| Job | Helfereinsatz mit Zeitangaben, Einsatzort und Punkten |
| Assignment | Zuweisung eines Mitglieds zu einem Einsatz |
| ReplacementRequest | Ersatzgesuch für einen zugewiesenen Einsatz |
| Comment | Kommentar zu einem Ersatzgesuch |

Die Entitäten werden in separaten MongoDB Collections gespeichert und über IDs miteinander verbunden.

Ein Mitglied kann mehrere Zuweisungen besitzen. Ein Helfereinsatz kann mehreren Mitgliedern zugewiesen werden. Eine Zuweisung kann mit einem Ersatzgesuch verbunden werden. Zu einem Ersatzgesuch können mehrere Kommentare erfasst werden.

## Zustandsdiagramm

Die Zustandsänderungen einer Einsatzzuweisung bilden einen wesentlichen Bestandteil der Geschäftslogik.

```mermaid
stateDiagram-v2
    [*] --> ASSIGNED
    ASSIGNED --> CANCELLED: Rechtzeitige Abmeldung
    ASSIGNED --> REPLACEMENT_REQUESTED: Ersatzgesuch erstellen
    ASSIGNED --> COMPLETED: Einsatz abschliessen
    ASSIGNED --> NO_SHOW: Nicht erschienen
    REPLACEMENT_REQUESTED --> REPLACED: Ersatz gefunden
    CANCELLED --> [*]
    COMPLETED --> [*]
    NO_SHOW --> [*]
    REPLACED --> [*]
```

Die zentralen Zustände sind:

- ASSIGNED: Ein Einsatz wurde einem Mitglied zugewiesen.
- CANCELLED: Das Mitglied hat sich rechtzeitig abgemeldet.
- REPLACEMENT_REQUESTED: Eine Ersatzperson wird gesucht.
- REPLACED: Eine Ersatzperson hat den Einsatz übernommen.
- COMPLETED: Der Einsatz wurde erfolgreich absolviert.
- NO_SHOW: Das Mitglied ist nicht erschienen.

Das Backend kontrolliert die fachlichen Voraussetzungen für Zustandswechsel. Dazu gehören beispielsweise Abmeldefristen und die Berechtigungen des angemeldeten Mitglieds.

## UI-Mockup

Für ClubPoints wurden sechs UI-Mockups erstellt. Diese dienten während der Entwicklung als visuelle Grundlage für die technische Umsetzung mit SvelteKit.

### 1. Login mit Auth0

![Login mit Auth0](doc/mockups/login.png)

Die Login-Seite ermöglicht Mitgliedern und Administratoren die Anmeldung über Auth0.

Geplante Funktionen:

- Anmeldung mit E-Mail und Passwort
- Sichere Authentifizierung
- Unterscheidung zwischen Mitgliedern und Administratoren
- Rollenabhängige Zugriffsberechtigungen

### 2. Mitglieder-Dashboard

![Mitglieder-Dashboard](doc/mockups/mitglieder-dashboard.png)

Das Mitglieder-Dashboard dient als zentrale Startseite für Vereinsmitglieder.

Geplante Funktionen:

- Anzeige des aktuellen Punktestandes
- Fortschrittsanzeige zum Jahresziel
- Berechnung der noch fehlenden Punkte
- Anzeige des möglichen offenen Betrags
- Übersicht der nächsten Dienste
- Zugriff auf die Ersatzsuche
- Benachrichtigungen

### 3. Dienstübersicht

![Dienstübersicht](doc/mockups/dienstuebersicht.png)

In der Dienstübersicht können Mitglieder ihre zugewiesenen Einsätze einsehen.

Geplante Funktionen:

- Übersicht aller zugewiesenen Dienste
- Anzeige von Datum, Uhrzeit und Einsatzort
- Anzeige der Punkte pro Dienst
- Unterscheidung verschiedener Einsatzstatus
- Such- und Filterfunktionen
- Übersicht verfügbarer Dienste
- Zugriff auf die Ersatzsuche

Die reguläre Zuweisung von Diensten erfolgt ausschliesslich durch Administratoren.

### 4. Ersatzsuche

![Ersatzsuche](doc/mockups/ersatzsuche.png)

Die Ersatzsuche ist eine zentrale Funktion von ClubPoints.

Geplante Funktionen:

- Ersatzgesuch erstellen
- Grund der Verhinderung angeben
- Kommentare verfassen
- Freiwilligen Anreiz für eine Übernahme anbieten
- Offene Ersatzgesuche anzeigen
- Ersatzgesuche übernehmen
- Status eines Ersatzgesuchs verfolgen
- Benachrichtigung bei erfolgreicher Ersatzsuche

### 5. Admin-Dashboard

![Admin-Dashboard](doc/mockups/admin-dashboard.png)

Das Admin-Dashboard stellt die zentrale Verwaltungsoberfläche für Administratoren dar.

Geplante Funktionen:

- Mitgliederübersicht
- Übersicht offener und besetzter Dienste
- Dienste erstellen und bearbeiten
- Mitglieder zu Diensten zuweisen
- Ersatzgesuche verwalten
- Punktestände kontrollieren
- Aktivitäten anzeigen

### 6. Punkteverwaltung

![Punkteverwaltung](doc/mockups/punkteverwaltung.png)

Die Punkteverwaltung ermöglicht Administratoren die zentrale Kontrolle der gesammelten Vereinspunkte.

Geplante Funktionen:

- Übersicht der Punktestände
- Suche nach Mitgliedern
- Filterung nach Teams
- Punkte bei abgeschlossenen Einsätzen vergeben
- Fehlerhafte Punktebuchungen korrigieren
- Anzeige des Jahresziels
- Berechnung fehlender Punkte
- Berechnung des möglichen offenen Betrags
- Einsicht in den Punkteverlauf

Die Mockups dokumentieren den ursprünglichen Funktionsumfang. Während der Implementation wurde die Benutzeroberfläche weiterentwickelt. Einzelne geplante Funktionen bleiben mögliche zukünftige Erweiterungen.

# Implementation

## Systemarchitektur

ClubPoints basiert auf einer getrennten Frontend- und Backend-Architektur.

Das Frontend kommuniziert über HTTP-Anfragen mit der REST API des Backends. Das Backend beinhaltet die Geschäftslogik, kontrolliert die Zugriffsberechtigungen und verwaltet die Daten in MongoDB Atlas.

Die Authentifizierung erfolgt über Auth0. Für die Generierung personalisierter Empfehlungen wurde Spring AI integriert.

```mermaid
flowchart TD
    U[Vereinsmitglied oder Administrator]
    F[SvelteKit Frontend]
    A[Auth0]
    B[Spring Boot Backend]
    D[(MongoDB Atlas)]
    K[Spring AI und LLM Gateway]

    U --> F
    F --> A
    A --> F
    F -->|REST API und JWT| B
    B --> D
    B --> K
```

Frontend und Backend werden unabhängig voneinander auf Microsoft Azure App Service bereitgestellt.

## Technologien

| Bereich | Technologie |
|---|---|
| Frontend | SvelteKit |
| Frontend-Sprache | TypeScript |
| Backend | Spring Boot 4.1.3 |
| Backend-Sprache | Java 25 |
| Datenbank | MongoDB Atlas |
| Datenbankzugriff | Spring Data MongoDB |
| Authentifizierung | Auth0 |
| Autorisierung | Spring Security |
| KI-Integration | Spring AI |
| KI-Modell | GPT-5.4-nano |
| Kommunikation | REST API und JSON |
| Testing | JUnit und Mockito |
| Code Coverage | JaCoCo |
| API Testing | Postman |
| Build Management | Maven und npm |
| Versionsverwaltung | Git und GitHub |
| Projektmanagement | GitHub Projects |
| CI/CD | GitHub Actions |
| Hosting | Microsoft Azure App Service |

## Backend

Das Backend wurde mit Java und Spring Boot entwickelt.

Für eine klare Trennung der Verantwortlichkeiten wurde eine mehrschichtige Architektur verwendet.

```mermaid
flowchart TD
    C[Controller Layer]
    S[Service Layer]
    R[Repository Layer]
    M[(MongoDB Atlas)]

    C --> S
    S --> R
    R --> M
```

### Controller Layer

Die Controller stellen die REST-Endpunkte zur Verfügung und nehmen HTTP-Anfragen entgegen.

[Controller-Implementationen](src/main/java/ch/zhaw/clubpoints/controller/)

### Service Layer

Die Service-Schicht beinhaltet die fachliche Geschäftslogik der Anwendung.

Dazu gehören:

- Verwaltung von Mitgliedern
- Verwaltung von Einsätzen
- Zuweisung von Mitgliedern
- Prüfung von Abmeldefristen
- Kontrolle von Zustandswechseln
- Verwaltung von Ersatzgesuchen
- Verwaltung von Kommentaren
- Berechnung und Vergabe von Punkten
- Generierung KI-gestützter Empfehlungen

[Service-Implementationen](src/main/java/ch/zhaw/clubpoints/service/)

### Repository Layer

Die Repository-Schicht verwaltet den Zugriff auf MongoDB Atlas.

Neben den grundlegenden Datenbankoperationen werden spezifische Abfragemethoden eingesetzt, beispielsweise zur Suche nach Zuweisungen anhand eines Mitglieds, eines Einsatzes oder eines bestimmten Status.

[Repository-Implementationen](src/main/java/ch/zhaw/clubpoints/repository/)

### Model Layer

Die Model-Schicht enthält die fachlichen Entitäten, Eigenschaften und Zustände der Anwendung.

[Model-Implementationen](src/main/java/ch/zhaw/clubpoints/model/)

## Frontend

Das Frontend wurde mit SvelteKit und TypeScript entwickelt.

Es kommuniziert ausschliesslich über die REST API mit dem Backend. Ein direkter Zugriff des Frontends auf die Datenbank findet nicht statt.

Die implementierte Benutzeroberfläche ist über folgende Adresse verfügbar:

[ClubPoints Live-Anwendung](https://clubpoints-frontend-g7acc9e2hcf7ckcm.italynorth-01.azurewebsites.net/)

### Login

Die Anmeldung erfolgt über Auth0. Nach erfolgreicher Authentifizierung werden die Daten des angemeldeten Mitglieds über den geschützten Backend-Endpunkt abgerufen.

Die verfügbaren Funktionen der Benutzeroberfläche richten sich nach der Rolle des Mitglieds.

### Mitglieder-Dashboard

Das Mitglieder-Dashboard bildet die zentrale Startseite für Vereinsmitglieder.

Es beinhaltet:

- Aktuelle Punktestände
- Persönliches Punkteziel
- Anzahl noch fehlender Punkte
- Visuelle Fortschrittsanzeige
- Zugewiesene Einsätze
- Unterschiedliche Einsatzstatus
- Ersatzgesuche
- Personalisierte KI-Empfehlungen

Die Fortschrittsanzeige visualisiert den aktuellen Stand beim Erreichen des persönlichen Punkteziels.

### Admin-Dashboard

Administratoren erhalten zusätzliche Verwaltungsfunktionen.

Dazu gehören:

- Mitglieder anzeigen und erfassen
- Einsätze erstellen und bearbeiten
- Mitglieder zu Einsätzen zuweisen
- Zuweisungen kontrollieren
- Einsätze als abgeschlossen markieren
- Nicht erschienene Mitglieder erfassen
- Punktestände kontrollieren

### Einsatzverwaltung

Jeder Helfereinsatz enthält fachliche Informationen wie:

- Titel
- Beschreibung
- Einsatzort
- Startzeit
- Endzeit
- Abmeldefrist
- Erreichbare Punkte
- Benötigte Anzahl Mitglieder

Mitglieder können ihre eigenen Zuweisungen einsehen und sich unter Einhaltung der Abmeldefrist abmelden.

Die reguläre Einsatzzuweisung erfolgt durch Administratoren.

### Ersatzgesuche und Kommentare

Kann ein Mitglied einen zugewiesenen Einsatz nach Ablauf der regulären Abmeldefrist nicht absolvieren, kann es ein Ersatzgesuch erstellen.

Andere Mitglieder können verfügbare Ersatzgesuche einsehen, Kommentare schreiben und Ersatzgesuche übernehmen.

Bei einer Übernahme wird die ursprüngliche Zuweisung entsprechend der Geschäftslogik angepasst.

Freiwillige Absprachen zwischen Mitgliedern können über die Kommentarfunktion erfolgen. Eine Zahlungsabwicklung ist nicht Bestandteil der Anwendung.

### Punkteverwaltung

Das Punktesystem bildet einen zentralen Bestandteil der Anwendung.

Mitglieder können ihren aktuellen Punktestand und das persönliche Punkteziel einsehen.

Administratoren können absolvierte Einsätze abschliessen, wodurch die entsprechenden Punkte vergeben werden.

### Gestaltung

In der abschliessenden Entwicklungsphase wurde die Benutzeroberfläche modernisiert.

Die Verbesserungen umfassen:

- Modernere Navigation
- Übersichtliche Dashboard-Karten
- Verbesserte Fortschrittsanzeige
- Einheitliche Buttons
- Farbliche Darstellung von Einsatzstatus
- Optisch hervorgehobene KI-Empfehlungen
- Responsive Gestaltung

Die endgültige Benutzeroberfläche kann direkt in der laufenden Azure-Anwendung überprüft werden. Separate aktuelle Implementierungsscreenshots sind in diesem README nicht enthalten.

### Quellcode

- [Frontend Repository](https://github.com/rishes-ss/clubpoints-frontend)
- [Dashboard Implementation](https://github.com/rishes-ss/clubpoints-frontend/blob/main/src/routes/+page.svelte)
- [API-Kommunikation](https://github.com/rishes-ss/clubpoints-frontend/blob/main/src/lib/api.ts)

## Authentifizierung und Autorisierung

Die Authentifizierung erfolgt über Auth0 mithilfe von OAuth 2.0 und JWT Access Tokens.

Das Frontend übermittelt bei geschützten API-Anfragen einen Access Token an das Backend.

Spring Security prüft den Token und ermittelt anhand der Auth0-ID die Rolle des entsprechenden Mitglieds.

Die Anwendung unterscheidet zwischen zwei Rollen:

### ADMIN

Administratoren besitzen erweiterte Verwaltungsberechtigungen.

Sie können:

- Mitglieder verwalten
- Einsätze erstellen und bearbeiten
- Mitglieder zu Einsätzen zuweisen
- Zuweisungen und Punktestände kontrollieren
- Einsätze abschliessen
- Nicht erschienene Mitglieder erfassen

### MEMBER

Mitglieder können:

- Eigene Mitgliedsdaten einsehen
- Eigene Punkte einsehen
- Eigene Zuweisungen einsehen
- Sich von eigenen Einsätzen abmelden
- Ersatzgesuche erstellen
- Ersatzgesuche übernehmen
- Kommentare verfassen
- KI-Empfehlungen abrufen

### Eigentumsbasierte Zugriffskontrolle

Neben der rollenbasierten Autorisierung werden bei geschützten Operationen auch Eigentumsprüfungen verwendet.

Dadurch wird verhindert, dass Mitglieder unberechtigt persönliche Informationen anderer Mitglieder abrufen oder deren eigene Zuweisungen verändern.

Die Zugriffskontrolle wird im Backend durchgesetzt und ist nicht ausschliesslich von der Benutzeroberfläche abhängig.

[SecurityConfig.java](src/main/java/ch/zhaw/clubpoints/security/SecurityConfig.java)

## REST API

Das Backend stellt REST-Endpunkte für die verschiedenen fachlichen Bereiche der Anwendung zur Verfügung.

### Mitglieder

| Methode | Endpunkt | Funktion |
|---|---|---|
| GET | /api/members | Mitglieder anzeigen |
| GET | /api/members/me | Angemeldetes Mitglied abrufen |
| GET | /api/members/{id} | Mitglied anhand der ID abrufen |
| POST | /api/members | Mitglied erstellen |
| PUT | /api/members/{id} | Mitglied bearbeiten |
| GET | /api/members/{id}/points | Punktestand abrufen |

### Einsätze

| Methode | Endpunkt | Funktion |
|---|---|---|
| GET | /api/jobs | Einsätze anzeigen |
| GET | /api/jobs/{id} | Einzelnen Einsatz anzeigen |
| POST | /api/jobs | Einsatz erstellen |
| PUT | /api/jobs/{id} | Einsatz bearbeiten |

### Zuweisungen

| Methode | Endpunkt | Funktion |
|---|---|---|
| GET | /api/assignments | Zuweisungen anzeigen |
| POST | /api/assignments | Mitglied einem Einsatz zuweisen |
| GET | /api/assignments/member/{id} | Zuweisungen eines Mitglieds abrufen |
| PUT | /api/assignments/{id}/cancel | Zuweisung stornieren |
| PUT | /api/assignments/{id}/complete | Einsatz abschliessen |
| PUT | /api/assignments/{id}/no-show | Nichterscheinen erfassen |

### Ersatzgesuche und Kommentare

| Methode | Endpunkt | Funktion |
|---|---|---|
| GET | /api/replacement-requests | Ersatzgesuche anzeigen |
| POST | /api/replacement-requests | Ersatzgesuch erstellen |
| PUT | /api/replacement-requests/{id}/accept | Ersatzgesuch übernehmen |
| GET | /api/replacement-requests/{id}/comments | Kommentare anzeigen |
| POST | /api/replacement-requests/{id}/comments | Kommentar erstellen |

### Künstliche Intelligenz

| Methode | Endpunkt | Funktion |
|---|---|---|
| GET | /api/recommendations/me | Personalisierte KI-Empfehlung abrufen |

Die API-Endpunkte werden durch Spring Security geschützt. Abhängig vom Endpunkt sind entsprechende Rollen oder Eigentumsberechtigungen erforderlich.

### Postman

Während der Entwicklung wurden die REST-Endpunkte mit Postman getestet.

Dazu wurde eine Postman Collection mit den verschiedenen fachlichen Bereichen der Anwendung erstellt.

Die exportierte Collection befindet sich im Verzeichnis:

[doc/postman/](doc/postman/)

Die öffentliche API-Dokumentation wird zusammen mit den weiteren Projektlinks in der Projektabgabe bereitgestellt.

## KI-Funktionen

### Personalisierte Einsatzempfehlungen mit Spring AI

ClubPoints integriert Spring AI zur Generierung personalisierter Einsatzempfehlungen.

Ziel der KI-Funktion ist es, Mitglieder dabei zu unterstützen, ihr individuelles Punkteziel zu erreichen.

Die Empfehlungen basieren auf tatsächlichen fachlichen Informationen aus der MongoDB-Datenbank.

Dabei werden insbesondere folgende Informationen berücksichtigt:

- Aktueller Punktestand
- Persönliches Punkteziel
- Noch fehlende Punkte
- Zukünftige Helfereinsätze
- Erreichbare Punkte pro Einsatz
- Einsatzorte
- Einsatzzeiten
- Bereits vorhandene Zuweisungen
- Verfügbare Einsatzplätze

Das Backend lädt die entsprechenden Informationen aus der Datenbank, filtert geeignete Einsätze und erstellt daraus einen dynamischen Prompt.

Spring AI übermittelt den Prompt an ein OpenAI-kompatibles LLM Gateway.

Die Empfehlung wird anschliessend im Frontend angezeigt.

### Ablauf der KI-Funktion

```mermaid
sequenceDiagram
    participant M as Mitglied
    participant F as Frontend
    participant B as Spring Boot
    participant D as MongoDB
    participant K as KI-Modell

    M->>F: Empfehlung anfordern
    F->>B: GET /api/recommendations/me
    B->>D: Mitglied und Einsätze abrufen
    D-->>B: Fachliche Daten
    B->>B: Relevante Informationen filtern
    B->>K: Dynamischen Prompt übermitteln
    K-->>B: Personalisierte Empfehlung
    B-->>F: Empfehlung als JSON
    F-->>M: Empfehlung anzeigen
```

### Beispiel

Ein Mitglied hat bisher 4 von 20 benötigten Punkten gesammelt.

Die KI kann geeignete zukünftige Dienste empfehlen und erläutern, wie viele Punkte durch diese Dienste erreicht werden könnten.

Dadurch erhält das Mitglied eine individuelle Entscheidungshilfe zur Erfüllung seines jährlichen Punkteziels.

### Mehrwert

Die KI-Funktion verarbeitet nicht lediglich eine allgemeine Benutzeranfrage, sondern berücksichtigt aktuelle Daten aus der Anwendung.

Der Mehrwert besteht insbesondere in:

- Individuellen Empfehlungen
- Berücksichtigung persönlicher Punktestände
- Berücksichtigung verfügbarer Einsätze
- Unterstützung bei der Planung zukünftiger Dienste
- Reduktion des manuellen Suchaufwands

Die KI nimmt keine eigenständigen Änderungen an der Datenbank vor und verändert keine Punktestände.

Die reguläre Zuweisung von Mitgliedern zu Einsätzen bleibt Aufgabe der Administratoren.

Da KI-generierte Antworten fehlerhaft sein können, dienen die Empfehlungen ausschliesslich als Unterstützung.

### Technische Umsetzung

- Spring AI
- OpenAI-kompatibles LLM Gateway
- GPT-5.4-nano
- Dynamische Prompt-Erstellung
- Fachliche Daten aus MongoDB
- Geschützter REST-Endpunkt
- Integration in die SvelteKit-Benutzeroberfläche

Der API-Key wird über eine Umgebungsvariable bereitgestellt und nicht im Quellcode gespeichert.

Die KI-Integration wurde lokal erfolgreich über Postman und das Frontend getestet.

### Quellcode

- [RecommendationService.java](src/main/java/ch/zhaw/clubpoints/service/RecommendationService.java)
- [RecommendationController.java](src/main/java/ch/zhaw/clubpoints/controller/RecommendationController.java)
- [Spring AI Konfiguration](src/main/resources/application.properties)
- [Maven Dependencies](pom.xml)
- [KI-Integration im Frontend](https://github.com/rishes-ss/clubpoints-frontend/blob/main/src/routes/+page.svelte)

## Testing

Zur Qualitätssicherung wurden automatisierte Tests mithilfe von JUnit und Mockito implementiert.

Die Tests überprüfen insbesondere fachliche Geschäftsregeln und das Verhalten der Service-Schicht.

Getestete Bereiche umfassen:

- Mitgliederverwaltung
- Einsatzverwaltung
- Zuweisungen
- Punkteverwaltung
- Ersatzgesuche
- Fehlerbehandlung

[Test-Implementationen](src/test/)

### Testresultate

Beim dokumentierten Testlauf wurden folgende Ergebnisse erreicht:

| Kennzahl | Ergebnis |
|---|---|
| Ausgeführte Tests | 34 |
| Fehlgeschlagene Tests | 0 |
| Errors | 0 |
| Übersprungene Tests | 0 |
| Maven Build | BUILD SUCCESS |

### Tests ausführen

Unter Linux oder macOS:

```bash
./mvnw clean verify
```

Unter Windows:

```powershell
.\mvnw.cmd clean verify
```

Für Testläufe ohne externe KI-Anfragen kann die KI-Funktion deaktiviert werden:

```powershell
$env:AI_CHAT_MODEL = "none"
.\mvnw.cmd clean verify
```

### Code Coverage mit JaCoCo

JaCoCo ist in den Maven-Build integriert.

Der Coverage-Report wird automatisch während des Maven-Verify-Prozesses erzeugt.

| Bereich | Instruction Coverage |
|---|---|
| Gesamte Anwendung | 56 % |
| Service-Schicht | 59 % |
| Controller-Schicht | 0 % |
| Security | 71 % |
| Model | 100 % |
| Config | 100 % |

Die gesamte Branch Coverage beträgt 46 %.

![JaCoCo Coverage](https://img.shields.io/badge/JaCoCo%20Coverage-56%25-yellow)

Das Coverage Badge basiert auf dem gemessenen Stand des dokumentierten Testlaufs und wird manuell aktualisiert.

Der generierte JaCoCo-Report befindet sich unter:

```text
target/site/jacoco/index.html
```

Die Surefire-Testreports befinden sich unter:

```text
target/surefire-reports/
```

Die vollständigen Reports werden separat in der Projektabgabe bereitgestellt.

Die Ergebnisse zeigen insbesondere bei der automatisierten Überprüfung der Controller-Schicht weiteres Verbesserungspotenzial.

### Manuelle Tests

Neben den automatisierten Tests wurden die REST-Endpunkte mit Postman überprüft.

Zusätzlich wurden die wichtigsten Abläufe über das Frontend getestet, darunter:

- Anmeldung über Auth0
- Rollenabhängige Anzeige
- Abrufen von Mitgliedsdaten
- Erstellung von Einsätzen
- Zuweisung von Mitgliedern
- Verwaltung von Ersatzgesuchen
- Kommentarfunktion
- Punkteverwaltung
- Generierung einer KI-Empfehlung

## Deployment und CI/CD

ClubPoints wird auf Microsoft Azure App Service betrieben.

Frontend und Backend wurden als separate Web Apps bereitgestellt.

### Backend Deployment

- Microsoft Azure App Service
- Linux
- Java 25
- Spring Boot
- Maven Build
- JAR Deployment
- MongoDB Atlas

[Backend Deployment](https://clubpoints-backend-cndhh5d2h7gpa3gh.italynorth-01.azurewebsites.net/)

[Backend GitHub Actions](https://github.com/rishes-ss/clubpoints-backend/actions)

### Frontend Deployment

- Microsoft Azure App Service
- Linux
- Node.js 24
- SvelteKit
- Automatisierter Build mit npm
- Bereitstellung der generierten Frontend-Dateien

[Frontend Deployment](https://clubpoints-frontend-g7acc9e2hcf7ckcm.italynorth-01.azurewebsites.net/)

[Frontend GitHub Actions](https://github.com/rishes-ss/clubpoints-frontend/actions)

### Continuous Integration und Continuous Deployment

Für beide Repositories wurden GitHub Actions Workflows erstellt.

Änderungen werden über Feature-Branches und Pull Requests in den Main-Branch integriert.

Bei Änderungen am Main-Branch werden die jeweiligen Build- und Deployment-Prozesse automatisch gestartet.

```mermaid
flowchart LR
    A[Feature Branch] --> B[Pull Request]
    B --> C[Main Branch]
    C --> D[GitHub Actions]
    D --> E[Build und Tests]
    E --> F[Azure Deployment]
    F --> G[Live Anwendung]
```

Der Backend-Build beinhaltet auch die automatisierte Ausführung der Maven-Tests.

Die Authentifizierung von GitHub Actions gegenüber Azure erfolgt mithilfe einer verwalteten Identität und föderierter Authentifizierung.

Sensible Konfigurationswerte werden über Umgebungsvariablen beziehungsweise GitHub Secrets bereitgestellt.

Die aktuell eingesetzte produktive Bereitstellung erfolgt als Code- beziehungsweise JAR-Deployment. Ein vollständiges Docker-basiertes Deployment ist noch nicht umgesetzt beziehungsweise nachgewiesen.

## Projektmanagement

Das Projekt wurde mithilfe von GitHub Issues und GitHub Projects organisiert.

Die Entwicklungsaufgaben wurden in einzelne Arbeitspakete unterteilt und über das Projektboard verwaltet.

Die Versionsverwaltung erfolgte mithilfe von Git, Feature-Branches und Pull Requests.

### Projektressourcen

- [GitHub Project](https://github.com/users/rishes-ss/projects/2)
- [Backend Issues](https://github.com/rishes-ss/clubpoints-backend/issues)
- [Frontend Issues](https://github.com/rishes-ss/clubpoints-frontend/issues)
- [Backend Pull Requests](https://github.com/rishes-ss/clubpoints-backend/pulls)
- [Frontend Pull Requests](https://github.com/rishes-ss/clubpoints-frontend/pulls)

### Entwicklungsbereiche

Die Entwicklung wurde in verschiedene fachliche und technische Arbeitspakete unterteilt:

1. Projektidee und Anforderungsanalyse
2. Erstellung der Boards
3. Erstellung der Diagramme und Mockups
4. Einrichtung der Backend-Architektur
5. Implementation der fachlichen Entitäten
6. Entwicklung der Geschäftslogik
7. Implementation der Authentifizierung
8. Entwicklung der Benutzeroberfläche
9. Verbindung zwischen Frontend und Backend
10. Testing und Qualitätssicherung
11. Einrichtung von CI/CD
12. Bereitstellung auf Microsoft Azure
13. Integration von Spring AI
14. Verbesserung des Frontend-Designs
15. Abschlussdokumentation

## Optionale Anforderungen

Über die grundlegende Implementation hinaus wurden zusätzliche fachliche und technische Funktionen umgesetzt.

### Komplexes fachliches Datenmodell

ClubPoints verwendet fünf miteinander verbundene fachliche Entitäten.

Die Beziehungen zwischen Mitgliedern, Einsätzen, Zuweisungen, Ersatzgesuchen und Kommentaren bilden unterschiedliche fachliche Abhängigkeiten ab.

### Erweiterte Geschäftslogik

Die Anwendung beinhaltet unter anderem:

- Zeitabhängige Abmeldefristen
- Unterschiedliche Zustände von Zuweisungen
- Überprüfung fachlicher Voraussetzungen
- Ersatzgesuche und deren Übernahme
- Punktevergabe bei abgeschlossenen Einsätzen
- Rollenbasierte Zugriffskontrolle
- Eigentumsbasierte Zugriffskontrolle

### Datenbankgestützte KI-Funktion

Die KI verwendet aufbereitete fachliche Daten aus MongoDB zur Erstellung personalisierter Einsatzempfehlungen.

Dadurch wird eine Verbindung zwischen Datenbank, Geschäftslogik, KI-Funktion und Benutzeroberfläche hergestellt.

### Erweiterte Benutzeroberfläche

Die Anwendung beinhaltet mehrere Verwaltungsbereiche, unterschiedliche Statusanzeigen, Fortschrittsbalken, interaktive Formulare und eine integrierte KI-Empfehlungsfunktion.

### Integration externer Dienste

Folgende externe Dienste wurden integriert:

- Auth0
- MongoDB Atlas
- OpenAI-kompatibles LLM Gateway
- Microsoft Azure App Service

# Fazit

## Stand der Implementation

ClubPoints wurde im Rahmen der Projektarbeit als funktionsfähige Full-Stack-Webanwendung entwickelt.

Die wesentlichen ursprünglich definierten fachlichen Funktionen wurden umgesetzt und die Anwendung wurde auf Microsoft Azure bereitgestellt.

### Implementierte Funktionen und Technologien

- [x] Projektidee und Anforderungsanalyse
- [x] Explore-Board
- [x] Create-Board
- [x] Evaluate-Board
- [x] Use-Case-Diagramm
- [x] Fachliches Datenmodell
- [x] Zustandsdiagramm
- [x] UI-Mockups
- [x] Spring Boot Backend
- [x] SvelteKit Frontend
- [x] MongoDB Atlas
- [x] REST API
- [x] Auth0 Authentifizierung
- [x] Rollenbasierte Autorisierung
- [x] Eigentumsbasierte Zugriffskontrolle
- [x] Mitgliederverwaltung
- [x] Einsatzverwaltung
- [x] Einsatzzuweisungen
- [x] Abmeldungen unter Berücksichtigung von Fristen
- [x] Ersatzgesuche
- [x] Übernahme von Ersatzgesuchen
- [x] Kommentarfunktion
- [x] Punkteverwaltung
- [x] Fortschrittsanzeige
- [x] Spring AI Integration
- [x] Personalisierte KI-Empfehlungen
- [x] Automatisierte JUnit-Tests
- [x] JaCoCo Code Coverage Report
- [x] Coverage Badge
- [x] Postman Collection
- [x] GitHub Actions
- [x] Azure Deployment von Frontend und Backend

## Offene Anforderungen

Trotz der erfolgreichen Implementation der zentralen Funktionen bestehen verschiedene Möglichkeiten zur Weiterentwicklung.

- [ ] Automatische E-Mail- und Push-Benachrichtigungen
- [ ] Erweiterte Such- und Filterfunktionen
- [ ] Automatische Jahresabrechnung
- [ ] Jahreswechsel des Punktesystems
- [ ] Export von Punkteständen
- [ ] Erweiterte administrative Auswertungen
- [ ] Vollständige Bearbeitungs- und Löschoperationen für geeignete Entitäten
- [ ] Erweiterung der Controller-Tests
- [ ] Verbesserung der Code Coverage
- [ ] Automatisierte End-to-End-Tests
- [ ] Vollständiges Docker-basiertes Deployment
- [ ] Ergänzung aktueller Implementierungsscreenshots
- [ ] Evaluation mit tatsächlichen Vereinsmitgliedern

Diese Anforderungen könnten im Rahmen einer weiteren Entwicklungsphase umgesetzt werden.

[Projektboard und Backlog](https://github.com/users/rishes-ss/projects/2)

## Persönliches Fazit

Die Entwicklung von ClubPoints bot die Möglichkeit, die im Modul Software Engineering 2 vermittelten Konzepte anhand eines realitätsnahen Anwendungsfalls umzusetzen.

Besonders wertvoll war die Entwicklung einer vollständigen Anwendung, welche verschiedene technische Komponenten miteinander verbindet.

Dazu gehören eine moderne Benutzeroberfläche, eine REST API, eine externe Datenbank, sichere Authentifizierung, automatisierte Tests und eine KI-Integration.

Eine zentrale Herausforderung bestand darin, die fachlichen Geschäftsregeln korrekt abzubilden und gleichzeitig eine einfache Bedienung der Anwendung sicherzustellen.

Auch die Einrichtung von GitHub Actions sowie die Bereitstellung von Frontend und Backend auf Microsoft Azure waren wichtige Bestandteile des Projekts.

Mit der zusätzlichen Integration von Spring AI konnte die Anwendung um eine Funktion erweitert werden, welche einen konkreten fachlichen Nutzen für die Vereinsmitglieder bietet.

Das Projekt zeigt, wie mithilfe moderner Webtechnologien ein bisher teilweise manueller organisatorischer Prozess digitalisiert und zentral verwaltet werden kann.

ClubPoints stellt damit eine funktionsfähige Grundlage für die zukünftige Digitalisierung der Vereinsorganisation dar.

# Referenzen

- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring AI](https://spring.io/projects/spring-ai)
- [Spring Security](https://spring.io/projects/spring-security)
- [Spring Data MongoDB](https://spring.io/projects/spring-data-mongodb)
- [SvelteKit](https://svelte.dev/docs/kit)
- [TypeScript](https://www.typescriptlang.org/)
- [MongoDB Atlas](https://www.mongodb.com/atlas)
- [Auth0](https://auth0.com/docs)
- [Microsoft Azure](https://azure.microsoft.com/)
- [GitHub Actions](https://docs.github.com/actions)
- [JUnit](https://junit.org/)
- [Mockito](https://site.mockito.org/)
- [JaCoCo](https://www.jacoco.org/)
- [Postman](https://www.postman.com/)

---

**ClubPoints – Semesterprojekt Software Engineering 2**

ZHAW – Zürcher Hochschule für Angewandte Wissenschaften

Herbstsemester 2026