
package pl.example.handswitcher;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class HandSwitcherScreen extends Screen {

    public HandSwitcherScreen() {
        super(Text.literal("HandSwitcher Plus"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Zamknij"),
            button -> this.close()
        ).dimensions(centerX - 100, centerY + 30, 200, 20).build());
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
