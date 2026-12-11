# PvP-Assist 4.5.0

Fabric-Mod für **Minecraft 1.21.11, 26.1, 26.2 und 26.3 (Java Edition)**.

PvP-Hilfe für Anarchy-Server: Waffen-Swaps, Auto-Totem, Smart-Gapple, Elytra-Mace, TNT-Cart u. v. m. Über ein **eigenes Menü** schaltest du jede Funktion einzeln an oder aus.

> Du nutzt **Meteor Client**? Dann nimm die Addon-Version: **[pvpassist-meteor](https://github.com/Joni231/pvpassist-meteor)** – dort ist jede Funktion ein eigenes Meteor-Modul.

## ⬇️ Download

Wähle deine Minecraft-Version:

| Minecraft | Download |
|---|---|
| **26.3** | [Version 4.5.0 für 26.3](https://github.com/Joni231/pvpassist/releases/tag/v4.5.0-mc26.3) |
| **26.2** | [Version 4.5.0 für 26.2](https://github.com/Joni231/pvpassist/releases/tag/v4.5.0-mc26.2) |
| **26.1** | [Version 4.5.0 für 26.1](https://github.com/Joni231/pvpassist/releases/tag/v4.5.0-mc26.1) |
| **1.21.11** | [Version 4.5.0 für 1.21.11](https://github.com/Joni231/pvpassist/releases/tag/v4.5.0-mc1.21.11) |

Im Release findest du die Datei `pvpassist-4.5.0+mc….jar`.

Alle Versionen: [Releases](https://github.com/Joni231/pvpassist/releases)

## Updates

Ab dieser Version prüft die Mod beim Start selbst, ob es auf GitHub eine neuere Version für deine Minecraft-Version gibt. Wenn ja, fragt sie dich im Hauptmenü, ob du aktualisieren willst. Die neue Datei wird heruntergeladen und ersetzt die alte, sobald du Minecraft beendest – beim nächsten Start ist das Update aktiv.

## Installieren

1. [Fabric Loader](https://fabricmc.net/use/installer/) für deine Minecraft-Version installieren.
2. [Fabric API](https://modrinth.com/mod/fabric-api) für deine Minecraft-Version herunterladen.
3. Die PvP-Assist-`.jar` und die Fabric-API-Datei in den Ordner `%appdata%\.minecraft\mods` legen.
4. Im Minecraft-Launcher das Fabric-Profil starten.
5. Unter **Optionen → Steuerung → PvP-Assist** die Tasten belegen (am Anfang ist keine belegt), vor allem **„Menü: Funktionen an/aus“**.

Benötigt Java 21 (für 1.21.11) bzw. Java 25 (für 26.x) – der Minecraft-Launcher bringt das automatisch mit.

Ausführliche Beschreibung aller Funktionen: [BESCHREIBUNG.md](BESCHREIBUNG.md)

## Selbst bauen

```
gradlew.bat build -Pmc=26.2
```

Statt `26.2` geht auch `1.21.11`, `26.1` oder `26.3`.

Die fertige Mod liegt danach in `build/libs/`. Bei jeder Änderung auf GitHub wird sie außerdem automatisch gebaut und unter „Releases“ veröffentlicht.

> Hinweis: Viele Server verbieten Client-Hilfen. Nutzung auf eigene Verantwortung.
