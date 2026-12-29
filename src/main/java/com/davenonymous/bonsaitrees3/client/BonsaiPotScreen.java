package com.davenonymous.bonsaitrees3.client;
import com.davenonymous.bonsaitrees3.blocks.*;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.inventory.Slot;
public class BonsaiPotScreen extends GuiContainer {
 private final BonsaiPotContainer container;
 public BonsaiPotScreen(BonsaiPotContainer c){super(c);container=c;xSize=176;ySize=165;}
 public void initGui(){super.initGui();buttonList.add(new GuiButton(1,guiLeft+65,guiTop+19,44,20,"Cut Tree"));}
 protected void actionPerformed(GuiButton b){/* Server-side packet pending. */}
 protected void drawGuiContainerBackgroundLayer(float partial,int mx,int my){int x=guiLeft,y=guiTop;drawRect(x,y,x+176,y+165,0xffc6c6c6);drawRect(x+3,y+3,x+173,y+162,0xffeeeeee);for(Object o:inventorySlots.inventorySlots){Slot s=(Slot)o;drawRect(x+s.xDisplayPosition-1,y+s.yDisplayPosition-1,x+s.xDisplayPosition+17,y+s.yDisplayPosition+17,0xff777777);}int fill=(int)(35*container.pot.getProgress(partial));drawRect(x+28,y+20,x+63,y+31,0xff333333);drawRect(x+28,y+20,x+28+fill,y+31,0xff33aa33);}
 protected void drawGuiContainerForegroundLayer(int mx,int my){fontRendererObj.drawString("Bonsai Pot",8,6,0x404040);fontRendererObj.drawString("Inventory",8,70,0x404040);}
}
