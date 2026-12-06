# PvP-Assist 4.4.0 (Fabric, Minecraft 26.2)

Du kämpfst, bewegst dich und baust selbst. Die Mod übernimmt nur Handgriffe, und zwar ausschließlich mit Mechaniken, die es im Spiel gibt. Sie gibt dir keine zusätzliche Reichweite und keinen Speed.

## Menü: Funktionen an/aus
Unter **Optionen → Steuerung → PvP-Assist** legst du eine Taste für **„Menü: Funktionen an/aus“** fest. Damit öffnest du eine Liste aller Funktionen. Ein Klick schaltet eine Funktion an oder aus, ganz oben gibt es den Hauptschalter für alles. Deine Auswahl wird gespeichert (`.minecraft\config\pvpassist.json`). Am Anfang ist alles an.

## Funktionen
- **Schwert-Swap:** Du schlägst mit dem Schwert. Im Moment des Treffers wechselt die Mod:
  - Blockt der Gegner, nimmt sie die **Axt** und bricht sein Schild.
  - Fällst du gerade, nimmt sie den **Density-Mace**.
  - In allen anderen Fällen nimmt sie den **Breach-Mace**.
  - Danach geht es im selben Tick zurück aufs Schwert. Das funktioniert bei jedem Ziel: Spieler, Mobs und alle anderen Entities.
- **Lunge-Swap:**
  - Nach dem ersten Stoß mit dem Lunge-Speer legt die Mod einen leeren Hotbar-Platz in die Hand.
  - Jeder weitere Linksklick löst einen Stoß aus, etwa alle 0,25 s, wenn ein Platz frei ist.
  - Wählst du selbst einen anderen Platz oder machst 3 s nichts, endet der Modus.
- **Auto-Totem:** Legt mit 100–200 ms Verzögerung ein Totem in die Nebenhand, aber nur wenn die Nebenhand leer ist.
- **Smart-Gapple und Essen:**
  - Im Notfall isst die Mod sofort einen Goldapfel.
  - Im Kampf bleibst du immer oben: Ist die Absorption weg oder fehlen dir mehr als 2 Herzen, gibt es in der nächsten ruhigen Sekunde einen Goldapfel.
  - Ist nichts los, isst sie dich mit normalem Essen ganz voll, also Hunger und Sättigung. Goldäpfel nimmt sie dafür nicht.
  - Sie isst immer genau ein Stück und lässt danach sofort los.
- **Selbst löschen:** Brennst du, setzt die Mod einen Wassereimer unter dich und nimmt das Wasser wieder auf. Im Nether passiert das nicht.
- **Cobweb:** Wird nur gesetzt, wenn der Gegner flieht oder isst oder wenn du dich mit wenig Leben zurückziehst. Danach gibt es mindestens 3 s Pause.
- **Gegner-Anzeige:** Rechts neben dem Fadenkreuz siehst du Name, Leben, Absorption und den Zustand jedes Rüstungsteils in %. Das gilt auch für Mobs.
- **Hotbar:** Die Mod holt die wichtigen Kampf-Items in freie Hotbar-Plätze.

## Hotkeys
Unter **Optionen → Steuerung → PvP-Assist** legst du sie selbst fest. Am Anfang sind sie nicht belegt.
- **Elytra-Mace:** Ziel ist, was du anschaust: Spieler, Mob oder Rüstungsständer. Ablauf: Elytra an → hochfliegen → Sturzflug → Brustpanzer an → Mace (vorher Axt, falls er blockt). Nochmal drücken bricht ab.
- **TNT-Cart:** Schau auf einen Boden in Reichweite, mindestens 2 Blöcke von dir entfernt. Die Mod spannt den Bogen etwa 0,5 s und zielt auf die Stelle. Dann passiert alles im selben Tick: Pfeil los, Schiene, TNT-Lore. Der Pfeil trifft die Lore, und sie explodiert sofort. Die Explosion trifft dich mit.
- **Sky-Mace:** Funktioniert ohne Elytra. Die Mod wirft eine Perle senkrecht hoch und einen Wind Charge hinterher. Der Wind Charge löst die Perle etwa 16 Blöcke über dir aus. Danach fällst du aufs Ziel, unterwegs mit Lunge-Stößen. Am Ende gibt es Axt und Density-Mace. Über dir muss freier Himmel sein.
- **Assist an/aus:** Schaltet alles aus und wieder an. Beim Start ist die Mod an.

Wenn du während eines Ablaufs die Maus bewegst, WASD, Springen oder Schleichen drückst, klickst oder den Hotbar-Platz wechselst, bricht er sofort ab. Die Kamera dreht sich bei jedem Bild weich weiter statt nur 20-mal pro Sekunde.

## Bauen
```
gradlew.bat build
```
Die Mod liegt danach in `build\libs\pvpassist-4.4.0.jar`.
