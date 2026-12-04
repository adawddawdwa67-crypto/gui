package nextech.gui;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public final class GuiEntrypoint implements ClientModInitializer {

    /** Chosen by me; the existing mod already uses R and Delete. */
    private static final int OPEN_KEY = GLFW.GLFW_KEY_RIGHT_SHIFT;

    private boolean openKeyWasDown;

    @Override
    public void onInitializeClient() {
        GuiState.set(SettingsStore.load());
        ClientTickEvents.END_CLIENT_TICK.register(this::onEndTick);
    }

    private void onEndTick(MinecraftClient client) {
        if (client.getWindow() == null) {
            return;
        }
        boolean down = GLFW.glfwGetKey(client.getWindow().getHandle(), OPEN_KEY) == GLFW.GLFW_PRESS;
        if (down && !openKeyWasDown && client.currentScreen == null && client.world != null) {
            client.setScreen(new TriggerScreen());
        }
        openKeyWasDown = down;
    }
}
