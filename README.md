# Notenverwaltung

*von Jasmine Fussen, Noa Gasche, Oliver Kälin, Oliver Meyer*

## Beschreibung
In dieser Applikation können für verschiedene Benutzer die Noten verwaltet werden. Jeder Benutzer kann mehrere Semester/Schuljahre erfasen. Darin können mehrere Kurse erfasst werden und pro Kurs können mehrere Noten erfasst werden.
Benutzer werden automatisch erstellt, wenn bei der Anmeldung ein neuer Benutzername eingegeben wird.

## Bedienung

### Datenbank
Die Daten werden im DB-File `src/main/resources/DB/marks.db` gespeichert. Dies ist im Projekt bereits mit Beispieldaten enthalten. Für die Erstellung einer neuen DB gibt es im gleichen Ordner die Datei `schema.sql`. Mit dem File `seed.sql` können in einer neuen DB direkt Beispieldaten eingefügt werden.

### App
Damit die App/der Client sich mit der DB verbinden kann, muss zuerst der Server gestartet werden (`src/main/java/ch/hftm/MarkManagementServer.java`).
Danach kann die App (`src/main/java/ch/hftm/App.java`) gestartet werden.

## Entwicklung
Deklaration zum Vorgehen der Entwicklung der App.

### Design
Das Design haben wir zuerst selbst in Figma erstellt. Dort haben wir die verschiedenen Seiten, Popups und Buttons definiert. Dies diente als Vorlage und Grundidee für das Design in unserer Applikation.
Für die Übernahme des Designs aus dem Figma in Java-FX haben wir uns erlaubt, KI als Unterstützung zu nehmen. Der Aufwand, alles selbst zu machen wäre sehr gross gewesen und wir wollten uns mehr auf die Entwicklung von Java fokusieren und uns nicht ewig mit dem designen in Java-FX rumschlagen.

### Java-Code
Der Java-Code wurde durchgehend von uns selbst erstellt. Dafür haben wir die Programm-Vorlagen aus dem Kurs und vorherige Java-Projekte zur Unterstützung genommen.