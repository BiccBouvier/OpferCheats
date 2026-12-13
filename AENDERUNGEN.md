# Opfercheats – Herkunft und Änderungen

Opfercheats enthält Code aus **Anubis** von **4ldenz** (Version 0.9.9, zurückübersetzt), lizenziert unter der
**GNU GPL v3** (siehe `LICENSE` und `src/main/resources/LICENSE_original.txt`). Opfercheats steht ebenfalls unter der GPL v3:
Wer es weitergibt, muss den Quellcode mitgeben.

Geändert von Opferchat (Dezember 2026):
- Name "Opfercheats", Mod-ID `opfercheats`, Pakete `net.opfercheats.*`, Asset-Ordner `opfercheats`, alle sichtbaren und internen Namen umbenannt.
- Design auf OpferChat umgestellt (Gelb `#FEE14D`, Navy), Wüsten-/Ägypten-Grafik ersetzt, eigenes Logo.
- Discord-Status abgeschaltet (die Discord-App-ID gehörte dem Original).
- Kleine Korrekturen am zurückübersetzten Code (Casts über `Object`), damit er baut.

Runde 11. Dezember 2026:
- Neues Modul-Menü: ein Fenster mit Kategorien und Suche links, Modul-Kacheln rechts
  (Name, Beschreibung, Schalter, Zahnrad für Einstellungen; Rechtsklick öffnet auch die Einstellungen).
- Cheats an/aus (`module/CheatMode.java`): Ohne `-Dopfercheats.cheats=true` zeigt das Menü nur normale Module
  (Zoom, Freelook, Fullbright, HUD, Sprint, …). Cheat-Module lassen sich dann auch per Taste nicht einschalten.
  Der Opferclient-Launcher setzt den Schalter, wenn beim Profil „Cheats“ an ist.
  Ohne Cheats bleibt in der Config gespeichert, welche Cheat-Module an waren; mit Cheats sind sie wieder an.
- Willkommensfenster mit Discord-Einladung entfernt, Discord-Link im Discord-Status entfernt,
  Wüsten-Module (Pharao-Kopfschmuck, schwebende Relikte, Relikt-Partikel) und Discord-Status ausgeblendet.
- Fenstertitel: „Minecraft 1.21.11 - Opferclient“. Kategorie „Opfercheats“ heißt jetzt „Client“.
- Lyrics-Abfrage (lrclib.net) nennt als Absender opferchat.com statt eines fremden GitHub-Links.

Runde 13. Dezember 2026:
- Bau repariert: Fabric Loom ist jetzt fest auf 1.19.7 gestellt (vorher 1.19-SNAPSHOT, das sich geändert hat)
  und braucht zum Bauen Java 25. Der Workflow nutzt deshalb Java 25. Die Mod selbst bleibt Java 21.
- Lokal getestet: `./gradlew build` läuft durch.
