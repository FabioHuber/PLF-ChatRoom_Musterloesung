# PLF - ChatRoom

**Thema:** Client-Server-Architektur, JavaFX, Multi-Threading, Observer-Pattern  
**Zeitrahmen:** 120 Minuten  
**Hilfsmittel:** Offizielle Java-Dokumentation, keine Internet-Recherche (außer Dokumentation)

---

## 1. Ausgangslage
In dieser PLF sollen Sie ein einfaches Multi-User-Chat-System entwickeln. Das System besteht aus einem zentralen Server, der Nachrichten empfängt und an alle verbundenen Teilnehmer weiterleitet, sowie einem JavaFX-Client zur grafischen Darstellung und Interaktion.

---

## 2. Aufgabenstellung: Der Chat-Server

Implementieren Sie einen robusten Chat-Server, der folgende Anforderungen erfüllt:

1.  **Konfiguration:** Der Server soll seine Verbindungsparameter (z.B. Port) aus einer externen Konfigurationsdatei laden.
2.  **Multi-User Fähigkeit:** Der Server muss in der Lage sein, mehrere Client-Verbindungen gleichzeitig und effizient zu verwalten.
3.  **Nachrichtenverteilung:** Implementieren Sie eine Logik, die empfangene Nachrichten an alle aktuell verbundenen Teilnehmer weiterleitet.
4.  **Thread-Safety:** Stellen Sie sicher, dass der gleichzeitige Zugriff auf gemeinsam genutzte Ressourcen (wie die Liste der Clients) abgesichert ist.
5.  **Protokollierung (optional):** Alle über den Server versendeten Nachrichten sollen dauerhaft in einer Datei gespeichert werden.

---

## 3. Aufgabenstellung: Der Client

Entwickeln Sie einen JavaFX-basierten Client, der eine saubere Trennung zwischen Netzwerklogik und Benutzeroberfläche aufweist.

### 3.1 Netzwerk-Kommunikation
*   Der Client soll die Verbindung zum Server aufbauen und die Verbindungsdaten ebenfalls aus einer Konfigurationsdatei beziehen.
*   Eingehende Nachrichten müssen asynchron verarbeitet werden, damit die Benutzeroberfläche nicht blockiert.

### 3.2 Architektur & UI
*   Wählen Sie ein geeignetes Entwurfsmuster, um die Netzwerk-Logik von der UI zu entkoppeln.
*   Die grafische Oberfläche ist in der Datei `chatview.fxml` definiert. Diese soll geladen und mit der notwendigen Logik verbunden werden.
*   Achten Sie auf die korrekte Aktualisierung der UI-Elemente aus dem Netzwerk-Thread heraus.
*   Benutzer sollen Nachrichten über ein Eingabefeld absenden können.

---

## 4. Bewertungsschema
*   **Server-Funktionalität (40%):** Korrekte Handhabung von Verbindungen, Multi-Threading, Nachrichtenverteilung und Persistenz.
*   **Client-Architektur & UI (40%):** Saubere Trennung von Logik und UI, asynchroner Empfang, korrekte Einbindung der FXML und UI-Updates.
*   **Code-Qualität & Robustheit (20%):** Exception-Handling, Konfigurationsmanagement, Thread-Safety und allgemeiner Programmierstil.

**Viel Erfolg!**
