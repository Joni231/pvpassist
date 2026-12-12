# PvP-Assist 4.5.1

Fabric-Mod für **Minecraft 1.21.11, 26.1, 26.2 und 26.3 (Java Edition)**.

PvP-Hilfe für Anarchy-Server: Waffen-Swaps, Auto-Totem, Smart-Gapple, Elytra-Mace, TNT-Cart u. v. m. Über ein **eigenes Menü** schaltest du jede Funktion einzeln an oder aus.

> Du nutzt **Meteor Client**? Dann nimm die **Meteor-Addon-Version** aus demselben Release – dort ist jede Funktion ein eigenes Meteor-Modul (siehe unten).

## ⬇️ Download

Wähle deine Minecraft-Version:

| Minecraft | Download |
|---|---|
| **26.3** | [Version 4.5.1 für 26.3](https://github.com/Joni231/pvpassist/releases/tag/v4.5.1-mc26.3) |
| **26.2** | [Version 4.5.1 für 26.2](https://github.com/Joni231/pvpassist/releases/tag/v4.5.1-mc26.2) |
| **26.1** | [Version 4.5.1 für 26.1](https://github.com/Joni231/pvpassist/releases/tag/v4.5.1-mc26.1) |
| **1.21.11** | [Version 4.5.1 für 1.21.11](https://github.com/Joni231/pvpassist/releases/tag/v4.5.1-mc1.21.11) |

Im Release findest du zwei Dateien – nimm **nur eine** davon:
- `pvpassist-4.5.1+mc….jar` → die normale Mod
- `pvpassist-meteor-4.5.1+mc….jar` → das Meteor-Addon (siehe unten)

Alle Versionen: [Releases](https://github.com/Joni231/pvpassist/releases)

## Updates

Ab dieser Version prüft die Mod beim Start selbst, ob es auf GitHub eine neuere Version für deine Minecraft-Version gibt. Wenn ja, fragt sie dich im Hauptmenü, ob du aktualisieren willst. Die neue Datei wird heruntergeladen und ersetzt die alte, sobald du Minecraft beendest – beim nächsten Start ist das Update aktiv.

## Meteor-Addon

Du nutzt **[Meteor Client](https://meteorclient.com)**? Dann nimm statt der normalen Mod die **Meteor-Addon-Version** (`pvpassist-meteor-….jar`, gleicher Download-Link oben). Im Meteor-Menü findest du sie in der Kategorie **„PvP-Assist“** – jede Funktion ist ein eigenes Modul:

| Modul | Was es macht |
|---|---|
| `sword-swap` | Beim Schlag kurz auf Axt (blockt der Gegner), Density-Mace (du fällst) oder Breach-Mace wechseln, danach zurück aufs Schwert. |
| `lunge-swap` | Nach dem ersten Speer-Stoß löst jeder Linksklick einen weiteren Stoß aus. |
| `totem-assist` | Legt mit kurzer, menschlicher Verzögerung ein Totem in die leere Nebenhand. |
| `smart-gapple` | Goldapfel im Notfall und im Kampf, normales Essen, wenn nichts los ist. |
| `self-extinguish` | Setzt Wasser unter dich, wenn du brennst, und nimmt es wieder auf. |
| `web-assist` | Spinnennetz, wenn der Gegner flieht, isst oder du dich zurückziehst. |
| `target-hud` | Name, Leben und Rüstung des Gegners neben dem Fadenkreuz. |
| `hotbar-fill` | Holt Kampf-Items aus dem Inventar in freie Hotbar-Plätze. |
| `elytra-mace` | **Ablauf:** Einschalten startet Elytra → hochfliegen → Sturzflug → Mace-Treffer. Schaltet sich danach selbst aus. |
| `tnt-cart` | **Ablauf:** Bogen, Schiene und TNT-Lore im selben Tick. Schaltet sich danach selbst aus. |
| `sky-mace` | **Ablauf:** Perle + Wind Charge, dann Mace von oben. Schaltet sich danach selbst aus. |

Tipp: Gib den drei Ablauf-Modulen (`elytra-mace`, `tnt-cart`, `sky-mace`) in Meteor eine Taste. Nochmal drücken bricht den Ablauf ab.

Für das Addon brauchst du Meteor Client für deine Minecraft-Version (bei 26.1: Meteor 26.1.2); die Fabric API ist dafür nicht nötig. Nicht zusammen mit der normalen Mod benutzen, sonst passiert alles doppelt.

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

Die fertige Mod liegt danach in `build/libs/`. Das Meteor-Addon baust du genauso im Ordner `meteor-addon`. Bei jeder Änderung auf GitHub wird sie außerdem automatisch gebaut und unter „Releases“ veröffentlicht.

> Hinweis: Viele Server verbieten Client-Hilfen. Nutzung auf eigene Verantwortung.
