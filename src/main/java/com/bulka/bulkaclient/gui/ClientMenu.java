package com.bulka.bulkaclient.gui;

import com.bulka.bulkaclient.BulkaClient;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.EnumChatFormatting;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class ClientMenu extends GuiScreen {
    private final List<GuiButton> controls = new ArrayList<GuiButton>();

    @Override
    public void initGui() {
        controls.clear();
        int center = width / 2;
        int top = height / 2 - 48;
        controls.add(new GuiButton(0, center - 100, top, 200, 20, fastPlaceLabel()));
        controls.add(new GuiButton(1, center - 100, top + 25, 200, 20, autoPlaceLabel()));
        controls.add(new GuiButton(2, center - 100, top + 50, 98, 20, "FastPlace delay: " + BulkaClient.getFastPlaceDelay() + " tick(s)"));
        controls.add(new GuiButton(3, center + 2, top + 50, 98, 20, "Increase delay"));
        controls.add(new GuiButton(4, center - 100, top + 75, 200, 20, "Done"));
        buttonList.addAll(controls);
    }

    private String fastPlaceLabel() {
        return "Fast Place: " + (BulkaClient.isFastPlaceEnabled() ? EnumChatFormatting.GREEN + "ON" : EnumChatFormatting.RED + "OFF");
    }

    private String autoPlaceLabel() {
        return "Auto Place (hold RMB): " + (BulkaClient.isAutoPlaceEnabled() ? EnumChatFormatting.GREEN + "ON" : EnumChatFormatting.RED + "OFF");
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 0) {
            BulkaClient.setFastPlaceEnabled(!BulkaClient.isFastPlaceEnabled());
            button.displayString = fastPlaceLabel();
        } else if (button.id == 1) {
            BulkaClient.setAutoPlaceEnabled(!BulkaClient.isAutoPlaceEnabled());
            button.displayString = autoPlaceLabel();
        } else if (button.id == 2) {
            BulkaClient.setFastPlaceDelay(BulkaClient.getFastPlaceDelay() - 1);
            updateDelayButton();
        } else if (button.id == 3) {
            BulkaClient.setFastPlaceDelay(BulkaClient.getFastPlaceDelay() + 1);
            updateDelayButton();
        } else if (button.id == 4) {
            mc.displayGuiScreen(null);
        }
    }

    private void updateDelayButton() {
        controls.get(2).displayString = "FastPlace delay: " + BulkaClient.getFastPlaceDelay() + " tick(s)";
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "bulkaClient", width / 2, height / 2 - 75, 0xFFFFFF);
        drawCenteredString(fontRendererObj, "Client-side click helpers; server rules still apply.", width / 2, height / 2 + 104, 0xAAAAAA);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
