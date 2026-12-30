
package pl.example.handswitcher;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.screen.slot.SlotActionType;

public class HandSwitcherScreen extends Screen {

    public HandSwitcherScreen() {
        super(Text.literal("HandSwitcher Plus"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Zamień ręce"),
            button -> {
                if (this.client != null && this.client.player != null
                        && this.client.interactionManager != null) {
                    this.client.interactionManager.clickSlot(
                        this.client.player.currentScreenHandler.syncId,
                        40,
                        0,
                        SlotActionType.SWAP,
                        this.client.player
                    );
                }
            }
        ).dimensions(centerX - 100, centerY - 10, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Zamknij"),
            button -> this.close()
        ).dimensions(centerX - 100, centerY + 25, 200, 20).build());
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
