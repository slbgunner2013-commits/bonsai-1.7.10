package com.davenonymous.bonsaitrees3.client;

import com.davenonymous.bonsaitrees3.blocks.BonsaiPotContainer;
import com.davenonymous.bonsaitrees3.network.CutBonsaiPacket;
import com.davenonymous.bonsaitrees3.network.Networking;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import org.lwjgl.opengl.GL11;

public class BonsaiPotScreen extends GuiContainer {
    private final BonsaiPotContainer container;
    private GuiButton cutButton;

    public BonsaiPotScreen(BonsaiPotContainer container) {
        super(container);
        this.container = container;
        this.xSize = 176;
        this.ySize = 165;
    }

    @Override
    public void initGui() {
        super.initGui();
        // Small, icon-only button beside the growth bar.
        cutButton = new GuiButton(1, guiLeft + 95, guiTop + 19, 18, 18, "");
        buttonList.add(cutButton);
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        if (cutButton != null) {
            cutButton.enabled = container.pot.getProgress(0) >= 1.0;
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (button.id == 1 && container.pot.getProgress(0) >= 1.0) {
            Networking.CHANNEL.sendToServer(new CutBonsaiPacket(
                container.pot.xCoord, container.pot.yCoord, container.pot.zCoord));
        }
    }

    private void slotFrame(int x, int y, int accent) {
        drawRect(x - 1, y - 1, x + 17, y + 17, 0xff4a4a4a);
        drawRect(x, y, x + 16, y + 16, 0xff262626);
        drawRect(x, y, x + 16, y + 1, accent);
        drawRect(x, y, x + 1, y + 16, accent);
        drawRect(x, y + 15, x + 16, y + 16, 0xff777777);
        drawRect(x + 15, y, x + 16, y + 16, 0xff777777);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partial, int mouseX, int mouseY) {
        int x = guiLeft;
        int y = guiTop;
        drawRect(x, y, x + 176, y + 165, 0xff424242);
        drawRect(x + 3, y + 3, x + 173, y + 162, 0xffd4d4d4);

        // Separate the pot controls from the player's inventory.
        drawRect(x + 5, y + 15, x + 171, y + 65, 0xffbcbcbc);
        drawRect(x + 5, y + 77, x + 171, y + 161, 0xffc5c5c5);

        for (Object obj : inventorySlots.inventorySlots) {
            Slot slot = (Slot) obj;
            int accent = 0xffeeeeee;
            if (slot.slotNumber == 0) accent = 0xff65b86d;       // Sapling
            else if (slot.slotNumber == 1) accent = 0xffae8052;  // Soil
            else if (slot.slotNumber >= 2 && slot.slotNumber <= 5) accent = 0xff668fcb;
            else if (slot.slotNumber >= 6 && slot.slotNumber <= 11) accent = 0xffd4b457;
            slotFrame(x + slot.xDisplayPosition, y + slot.yDisplayPosition, accent);
        }

        drawRect(x + 28, y + 20, x + 92, y + 33, 0xff222222);
        drawRect(x + 29, y + 21, x + 91, y + 32, 0xff555555);
        int fill = (int) (62 * Math.max(0.0, Math.min(1.0, container.pot.getProgress(partial))));
        drawRect(x + 29, y + 21, x + 29 + fill, y + 32, 0xff33aa33);
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        fontRendererObj.drawString("Bonsai Pot", 8, 5, 0x303030);
        fontRendererObj.drawString("Inventory", 8, 69, 0x303030);
        int percent = (int) (container.pot.getProgress(0) * 100);
        String progress = percent + "%";
        fontRendererObj.drawStringWithShadow(progress, 60 - fontRendererObj.getStringWidth(progress) / 2, 23, 0xffffff);

        // Draw the axe icon above the small vanilla button.
        GL11.glPushMatrix();
        GL11.glEnable(GL11.GL_DEPTH_TEST);
        itemRender.renderItemAndEffectIntoGUI(fontRendererObj, mc.getTextureManager(), new ItemStack(Items.iron_axe), 96, 20);
        GL11.glPopMatrix();
    }
}
