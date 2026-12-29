package com.davenonymous.bonsaitrees3.blocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
public class BonsaiPotContainer extends Container {
 public final BonsaiPotBlockEntity pot;
 public BonsaiPotContainer(InventoryPlayer inv,BonsaiPotBlockEntity pot){this.pot=pot;
  addSlotToContainer(new Slot(pot,0,8,20){public boolean isItemValid(ItemStack s){return pot.isItemValidForSlot(0,s);}public int getSlotStackLimit(){return 1;}});
  addSlotToContainer(new Slot(pot,1,8,40){public boolean isItemValid(ItemStack s){return pot.isItemValidForSlot(1,s);}public int getSlotStackLimit(){return 1;}});
  for(int i=0;i<4;i++)addSlotToContainer(new Slot(pot,2+i,35+i*18,40){public boolean isItemValid(ItemStack s){return false;}});
  for(int i=0;i<6;i++)addSlotToContainer(new Slot(pot,6+i,116+(i%3)*18,20+(i/3)*20){public boolean isItemValid(ItemStack s){return false;}});
  for(int r=0;r<3;r++)for(int c=0;c<9;c++)addSlotToContainer(new Slot(inv,c+r*9+9,8+c*18,81+r*18));
  for(int c=0;c<9;c++)addSlotToContainer(new Slot(inv,c,8+c*18,139));
 }
 public boolean canInteractWith(EntityPlayer p){return pot.isUseableByPlayer(p);}
 public ItemStack transferStackInSlot(EntityPlayer p,int index){return null;}
}
