
package pl.example.handswitcher;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import org.lwjgl.glfw.GLFW;

public class HandSwitcherClient implements ClientModInitializer {
    private static KeyBinding openGuiKey;
    private static KeyBinding swapHandsKey;

    @Override
    public void onInitializeClient() {
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.handswitcherplus.open",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_H,
            "category.handswitcherplus"
        ));

        swapHandsKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.handswitcherplus.swap",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_G,
            "category.handswitcherplus"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.player != null && client.currentScreen == null) {
                    client.setScreen(new HandSwitcherScreen());
                }
            }

            while (swapHandsKey.wasPressed()) {
                if (client.player != null && client.currentScreen == null) {
                    client.player.networkHandler.sendPacket(
                        new net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket(
                            net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND,
                            client.player.getBlockPos(),
                            client.player.getHorizontalFacing()
                        )
                    );
                }
            }
        });
    }
}
