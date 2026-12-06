package com.bulka.bulkaclient;

import com.bulka.bulkaclient.gui.ClientMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

@Mod(modid = BulkaClient.MODID, name = BulkaClient.NAME, version = BulkaClient.VERSION, clientSideOnly = true, acceptedMinecraftVersions = "[1.8.9]")
public final class BulkaClient {
    public static final String MODID = "bulkaclient";
    public static final String NAME = "bulkaClient";
    public static final String VERSION = "1.0.0";

    private static final Minecraft MC = Minecraft.getMinecraft();
    private static KeyBinding menuKey;
    private static boolean fastPlaceEnabled = true;
    private static boolean autoPlaceEnabled = false;
    private static int fastPlaceDelay = 1;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        menuKey = new KeyBinding("bulkaClient menu", Keyboard.KEY_RSHIFT, "bulkaClient");
        ClientRegistry.registerKeyBinding(menuKey);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        if (menuKey != null && menuKey.isPressed() && MC.currentScreen == null) {
            MC.displayGuiScreen(new ClientMenu());
        }
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || MC.thePlayer == null || MC.theWorld == null || MC.currentScreen != null) {
            return;
        }

        // Only adjust the vanilla client click cooldown. No packets or server-side state are altered.
        boolean useHeld = Mouse.isButtonDown(1) || MC.gameSettings.keyBindUseItem.isKeyDown();
        if (!useHeld || MC.playerController == null) {
            return;
        }

        if (autoPlaceEnabled) {
            // One ordinary vanilla interaction opportunity per client tick at most.
            MC.rightClickDelayTimer = Math.min(MC.rightClickDelayTimer, 1);
        } else if (fastPlaceEnabled) {
            MC.rightClickDelayTimer = Math.min(MC.rightClickDelayTimer, fastPlaceDelay);
        }
    }

    public static boolean isFastPlaceEnabled() { return fastPlaceEnabled; }
    public static void setFastPlaceEnabled(boolean enabled) { fastPlaceEnabled = enabled; }
    public static boolean isAutoPlaceEnabled() { return autoPlaceEnabled; }
    public static void setAutoPlaceEnabled(boolean enabled) { autoPlaceEnabled = enabled; }
    public static int getFastPlaceDelay() { return fastPlaceDelay; }
    public static void setFastPlaceDelay(int delay) { fastPlaceDelay = Math.max(1, Math.min(4, delay)); }
}
