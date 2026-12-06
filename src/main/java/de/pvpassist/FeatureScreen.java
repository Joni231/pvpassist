package de.pvpassist;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Menue mit allen Funktionen: Klick schaltet an/aus, wird sofort gespeichert.
 * Ganz oben der Hauptschalter (alles an/aus).
 */
public class FeatureScreen extends Screen {
	private static final int ROW = 22;
	private static final int BTN_W = 160;
	private static final int GAP = 8;

	public FeatureScreen() {
		super(Component.literal("PvP-Assist – Funktionen"));
	}

	@Override
	protected void init() {
		Features.F[] all = Features.F.values();
		int perCol = (all.length + 1) / 2;          // zwei Spalten
		int rows = perCol + 2;                        // Hauptschalter + Funktionen + Fertig
		int top = Math.max(28, (this.height - rows * ROW - 12) / 2);
		int full = BTN_W * 2 + GAP;
		int left = this.width / 2 - full / 2;
		int y = top;

		addRenderableWidget(Button.builder(mainLabel(), b -> {
				PvpAssist.setEnabled(!PvpAssist.enabled);
				b.setMessage(mainLabel());
			})
			.bounds(left, y, full, 20)
			.tooltip(Tooltip.create(Component.literal("Schaltet alle Funktionen auf einmal aus und wieder an.")))
			.build());
		y += ROW + 6;

		for (int i = 0; i < all.length; i++) {
			Features.F f = all[i];
			int col = i / perCol;
			int row = i % perCol;
			addRenderableWidget(Button.builder(label(f), b -> {
					Features.set(f, !Features.on(f));
					PvpAssist.onFeatureChanged(f);
					b.setMessage(label(f));
				})
				.bounds(left + col * (BTN_W + GAP), y + row * ROW, BTN_W, 20)
				.tooltip(Tooltip.create(Component.literal(f.info)))
				.build());
		}
		y += perCol * ROW + 6;

		addRenderableWidget(Button.builder(Component.literal("Fertig"), b -> onClose())
			.bounds(left, y, full, 20)
			.build());
	}

	private static Component mainLabel() {
		return Component.literal("PvP-Assist: " + (PvpAssist.enabled ? "§aAN" : "§cAUS"));
	}

	private static Component label(Features.F f) {
		return Component.literal(f.label + ": " + (Features.on(f) ? "§aAN" : "§cAUS"));
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
		super.extractRenderState(g, mouseX, mouseY, delta);
		g.centeredText(this.font, this.title, this.width / 2, 12, 0xFFFFFFFF);
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}
}
