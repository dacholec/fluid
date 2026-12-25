package fluid;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
    public MenuScreen() { super(Component.literal("fluid")); }

    @Override
    protected void init() {
        Options o = Minecraft.getInstance().options;
        String[] own = {"Licznik FPS","Koordynaty","Kierunek","Zegar","Ping","CPS","Klawisze WASD","Trwałość przedmiotu","Trwałość zbroi","Pamięć RAM","Spotify","Dzień gry","Prędkość","Poziom światła","Auto sprint","Zoom (C)","Cień tekstu","Tło HUD","Tęczowy kolor","HUD po prawej"};
        String[] vanillaNames = {"Kołysanie widoku","Napisy dźwięków","Auto skok","Cienie mobów","VSync","Kucanie przełączane","Bez błysków piorunów","Kolory czatu","Linki na czacie","Ciemny ekran startowy","Tło tylko czatu","Ikona zapisu","Mniej danych F3"};
        List<OptionInstance<Boolean>> vanilla = List.of(o.bobView(),o.showSubtitles(),o.autoJump(),o.entityShadows(),o.enableVsync(),o.toggleCrouch(),o.hideLightningFlash(),o.chatColors(),o.chatLinks(),o.darkMojangStudiosBackground(),o.backgroundForChatOnly(),o.showAutosaveIndicator(),o.reducedDebugInfo());
        for (int i = 0; i < 33; i++) {
            final int n = i;
            String name = n < 20 ? own[n] : vanillaNames[n - 20];
            java.util.function.BooleanSupplier get = () -> n < 20 ? Fluid.on[n] : vanilla.get(n - 20).get();
            int w = Math.min(130, width / 3 - 6);
            addRenderableWidget(Button.builder(label(name, get.getAsBoolean()), b -> {
                if (n < 20) { Fluid.on[n] = !Fluid.on[n]; Fluid.save(); }
                else { vanilla.get(n - 20).set(!get.getAsBoolean()); o.save(); }
                b.setMessage(label(name, get.getAsBoolean()));
            }).bounds(width / 2 + (n % 3 - 1) * (w + 4) - w / 2, 6 + n / 3 * ((height - 12) / 11), w, Math.min(20, (height - 12) / 11 - 1)).build());
        }
    }

    private static Component label(String name, boolean v) {
        return Component.literal((v ? "§a● §r" : "§8● §r") + name);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
