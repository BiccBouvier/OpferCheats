# Opferclient (Anubis-Basis, OpferChat-Design)

Fabric-Client für Minecraft **1.21.11**. Basiert auf **Anubis** von 4ldenz (GPL-3.0), Design auf OpferChat umgebaut. Was geändert wurde: `AENDERUNGEN.md`.

## Bauen über GitHub (vom Handy)
1. Auf GitHub ein **neues** Repository anlegen (z. B. `Opferclient-Anubis`), nicht das alte OpferClient-Repo nehmen, sonst mischen sich beide Projekte.
2. Die zwei Workflow-Dateien anlegen: "Add file" → "Create new file", als Name `.github/workflows/unpack.yml` eintippen, Inhalt aus dieser ZIP einfügen, speichern. Dasselbe für `.github/workflows/build.yml`.
3. `opferclient-anubis.zip` hochladen ("Add file" → "Upload files").
4. Der Workflow entpackt und baut. Fertige Datei: Reiter **Actions** → letzter Lauf → unten **Artifacts** → `opferclient-anubis-jar`.

## Technik
- Der Code ist aus Anubis 0.9.9 zurückübersetzt und nutzt die Fabric-Nummern-Namen (`class_310` usw.). Deshalb `mappings loom.layered {}` in `build.gradle`.
- Bilder, Schriften, Shader und eingebettete Bibliotheken (ImGui, Netty-Proxy, Fabric-API-Teile) kommen aus der Anubis-Datei und liegen in `src/main/resources`.
- Mod-ID bleibt `anubisplus`. Nicht zusammen mit der alten Anubis-Datei in den `mods`-Ordner legen.
