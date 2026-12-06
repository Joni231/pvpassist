# PvP-Assist 4.4.0

Fabric-Mod für **Minecraft 26.2 (Java Edition)**.

PvP-Hilfe für Anarchy-Server: Waffen-Swaps, Auto-Totem, Smart-Gapple, Elytra-Mace, TNT-Cart u. v. m. Über ein **eigenes Menü** schaltest du jede Funktion einzeln an oder aus.

> Du nutzt **Meteor Client**? Dann nimm die Addon-Version: **[pvpassist-meteor](https://github.com/Joni231/pvpassist-meteor)** – dort ist jede Funktion ein eigenes Meteor-Modul.

## ⬇️ Download

**[Neueste Version herunterladen](https://github.com/Joni231/pvpassist/releases/latest)** – dort unter „Assets“ die `.jar`-Datei anklicken.

## Installieren

1. [Fabric Loader](https://fabricmc.net/use/installer/) für Minecraft 26.2 installieren.
2. [Fabric API](https://modrinth.com/mod/fabric-api) für 26.2 herunterladen.
3. Die PvP-Assist-`.jar` und die Fabric-API-Datei in den Ordner `%appdata%\.minecraft\mods` legen.
4. Im Minecraft-Launcher das Fabric-Profil starten.
5. Unter **Optionen → Steuerung → PvP-Assist** die Tasten belegen (am Anfang ist keine belegt), vor allem **„Menü: Funktionen an/aus“**.

Benötigt Java 25.

Ausführliche Beschreibung aller Funktionen: [BESCHREIBUNG.md](BESCHREIBUNG.md)

## Selbst bauen

```
gradlew.bat build
```

Die fertige Mod liegt danach in `build/libs/`. Bei jeder Änderung auf GitHub wird sie außerdem automatisch gebaut und unter „Releases“ veröffentlicht.

> Hinweis: Viele Server verbieten Client-Hilfen. Nutzung auf eigene Verantwortung.
