package de.pvpassist;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

/**
 * PvP-Assist 4.0.0
 *
 * Du kaempfst selbst. Die Mod nimmt dir nur Handgriffe ab und nutzt dabei
 * ausschliesslich Vanilla-Mechaniken (u. a. Attribute Swapping, MC-28289).
 * Keine extra Reichweite, kein Speed, nichts was das Spiel nicht hergibt.
 */
public class PvpAssist implements ClientModInitializer {
	public static boolean enabled = true;

	/** Wer gerade Haende/Hotbar exklusiv benutzt (Elytra-Mace, TNT-Cart, Essen). null = niemand. */
	private static String busyOwner = null;

	private static KeyMapping toggleKey, elytraKey, tntKey, skyKey;

	@Override
	public void onInitializeClient() {
		KeyMapping.Category cat = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("pvpassist", "main"));
		// Alle Tasten absichtlich ohne Belegung - du legst sie selbst unter Optionen > Steuerung fest.
		toggleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.pvpassist.toggle", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, cat));
		elytraKey = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.pvpassist.elytramace", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, cat));
		tntKey = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.pvpassist.tntcart", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, cat));
		skyKey = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.pvpassist.skymace", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, cat));

		ClientTickEvents.END_CLIENT_TICK.register(PvpAssist::tick);
		// Wird bei jedem Bild aufgerufen -> weiche Kameradrehung bei Elytra-Mace / TNT-Cart (zeichnet nichts)
		HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("pvpassist", "smooth_rotation"), (graphics, delta) -> {
			Rot.frame();
			TargetHud.render(graphics);
		});
	}

	private static void tick(Minecraft mc) {
		if (mc.player == null || mc.level == null || mc.gameMode == null) {
			resetAll();
			return;
		}

		while (toggleKey.consumeClick()) {
			enabled = !enabled;
			if (!enabled) resetAll();
			msg(enabled ? "§aAN" : "§cAUS");
		}
		while (elytraKey.consumeClick()) {
			if (!enabled) msg("Assist ist aus.");
			else ElytraMace.toggle();
		}
		while (tntKey.consumeClick()) {
			if (!enabled) msg("Assist ist aus.");
			else TntCart.toggle();
		}
		while (skyKey.consumeClick()) {
			if (!enabled) msg("Assist ist aus.");
			else SkyMace.toggle();
		}

		if (!enabled || !mc.player.isAlive()) {
			if (busyOwner != null) resetAll();
			return;
		}

		// Reihenfolge = Prioritaet
		AutoTotem.tick();
		ElytraMace.tick();
		TntCart.tick();
		SkyMace.tick();
		SmartGapple.tick();
		Extinguish.tick();
		WebAssist.tick();
		Lunge.tick();
		HotbarFill.tick();
	}

	private static void resetAll() {
		ElytraMace.stop(null);
		TntCart.stop(null);
		SkyMace.stop(null);
		SmartGapple.stop();
		Lunge.reset();
		Rot.clear();
		busyOwner = null;
	}

	// --- Sperre, damit sich zwei Ablaeufe nicht gegenseitig die Hotbar verstellen ---

	public static boolean busy() {
		return busyOwner != null;
	}

	public static boolean busyBy(String owner) {
		return owner.equals(busyOwner);
	}

	public static boolean claim(String owner) {
		if (busyOwner != null && !busyOwner.equals(owner)) return false;
		busyOwner = owner;
		return true;
	}

	public static void release(String owner) {
		if (owner.equals(busyOwner)) busyOwner = null;
	}

	public static void msg(String text) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.player != null) mc.player.sendSystemMessage(Component.literal("§6[PvP-Assist] §f" + text));
	}
}
