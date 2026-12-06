package de.pvpassist;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Welche Funktionen aktiv sind. Wird im Menue (eigene Taste) umgeschaltet
 * und in .minecraft/config/pvpassist.json gespeichert.
 */
public final class Features {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

	/** Eine Funktion im Menue: Schluessel in der Datei, Name, kurze Erklaerung. */
	public enum F {
		SWORD_SWAP("schwertSwap", "Schwert-Swap", "Beim Schlag kurz auf Axt / Breach- / Density-Mace wechseln."),
		LUNGE_SWAP("lungeSwap", "Lunge-Swap", "Nach dem ersten Speer-Stoss schnelle Folgestoesse per Linksklick."),
		AUTO_TOTEM("autoTotem", "Auto-Totem", "Legt ein Totem in die leere Nebenhand."),
		SMART_GAPPLE("smartGapple", "Smart-Gapple & Essen", "Goldaepfel im Kampf, normales Essen in Ruhe."),
		EXTINGUISH("selbstLoeschen", "Selbst loeschen", "Wassereimer unter dich, wenn du brennst."),
		COBWEB("cobweb", "Cobweb", "Spinnennetz, wenn der Gegner flieht oder isst."),
		TARGET_HUD("gegnerAnzeige", "Gegner-Anzeige", "Leben und Ruestung des Gegners neben dem Fadenkreuz."),
		HOTBAR_FILL("hotbarFuellen", "Hotbar auffuellen", "Holt Kampf-Items in freie Hotbar-Plaetze."),
		ELYTRA_MACE("elytraMace", "Elytra-Mace (Taste)", "Hotkey: hochfliegen, Sturzflug, Mace-Treffer."),
		TNT_CART("tntCart", "TNT-Cart (Taste)", "Hotkey: Bogen, Schiene, TNT-Lore im selben Tick."),
		SKY_MACE("skyMace", "Sky-Mace (Taste)", "Hotkey: Perle + Wind Charge, dann Mace von oben.");

		public final String key;
		public final String label;
		public final String info;

		F(String key, String label, String info) {
			this.key = key;
			this.label = label;
			this.info = info;
		}
	}

	/** Gespeicherter Zustand (true = an). Neue Funktionen sind automatisch an. */
	private static final java.util.EnumMap<F, Boolean> ON = new java.util.EnumMap<>(F.class);

	static {
		for (F f : F.values()) ON.put(f, true);
	}

	private Features() {
	}

	public static boolean on(F f) {
		return ON.getOrDefault(f, true);
	}

	public static void set(F f, boolean value) {
		ON.put(f, value);
		save();
	}

	private static Path file() {
		return FabricLoader.getInstance().getConfigDir().resolve("pvpassist.json");
	}

	public static void load() {
		Path p = file();
		if (!Files.exists(p)) {
			save();
			return;
		}
		try (Reader r = Files.newBufferedReader(p, StandardCharsets.UTF_8)) {
			java.util.Map<?, ?> m = GSON.fromJson(r, java.util.Map.class);
			if (m == null) return;
			for (F f : F.values()) {
				if (m.get(f.key) instanceof Boolean b) ON.put(f, b);
			}
		} catch (Exception e) {
			// kaputte Datei -> alles an lassen
		}
	}

	public static void save() {
		java.util.Map<String, Boolean> m = new java.util.LinkedHashMap<>();
		for (F f : F.values()) m.put(f.key, on(f));
		try {
			Files.createDirectories(file().getParent());
			try (Writer w = Files.newBufferedWriter(file(), StandardCharsets.UTF_8)) {
				GSON.toJson(m, w);
			}
		} catch (Exception e) {
			// nicht schlimm - dann gilt es nur bis zum Neustart
		}
	}
}
