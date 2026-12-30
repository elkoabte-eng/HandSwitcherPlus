
package pl.example.handswitcher;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class HandSwitcherClient implements ClientModInitializer {

    private static KeyBinding swapHandsKey;
    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {

        swapHandsKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.handswitcherplus.swap",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                "category.handswitcherplus"
            )
        );

        openGuiKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.handswitcherplus.gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                "category.handswitcherplus"
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (swapHandsKey.wasPressed()) {
                if (client.player != null && client.interactionManager != null
                        && client.currentScreen == null) {
                    client.interactionManager.clickSlot(
                        client.player.currentScreenHandler.syncId,
                        40,
                        0,
                        net.minecraft.screen.slot.SlotActionType.SWAP,
                        client.player
                    );
                }
            }

            while (openGuiKey.wasPressed()) {
                if (client.player != null && client.currentScreen == null) {
                    client.setScreen(new HandSwitcherScreen());
                }
            }
        });
    }
}
