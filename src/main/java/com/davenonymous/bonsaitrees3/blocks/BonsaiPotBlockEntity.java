package com.davenonymous.bonsaitrees3.blocks;
import com.davenonymous.bonsaitrees3.registry.TreeRegistry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.*;
import net.minecraft.tileentity.TileEntity;
public class BonsaiPotBlockEntity extends TileEntity implements IInventory {
 // 0 sapling, 1 soil, 2-5 upgrades (reserved), 6-11 output
 private ItemStack[] items=new ItemStack[12];
 public int growTicks=0, requiredTicks=200, modelRotation=0;
 public boolean hasSapling(){return items[0]!=null;}
 public boolean hasSoil(){return items[1]!=null;}
 public int saplingMeta(){return hasSapling()?items[0].getItemDamage():0;}
 public double getProgress(float partial){return hasSoil()&&hasSapling()?Math.min(1d,(growTicks+partial)/(double)Math.max(1,requiredTicks)):0;}
 @Override public void updateEntity(){if(worldObj==null||worldObj.isRemote)return; if(!hasSoil()||!hasSapling())return;requiredTicks=TreeRegistry.growthTicks(items[1]);if(growTicks<requiredTicks){growTicks++;if(growTicks%10==0)worldObj.markBlockForUpdate(xCoord,yCoord,zCoord);markDirty();}}
 public boolean insertHeld(EntityPlayer player){ItemStack held=player.getCurrentEquippedItem();if(held==null)return false;int slot=-1;if(!hasSoil()&&TreeRegistry.isSoil(held))slot=1;else if(!hasSapling()&&TreeRegistry.isSapling(held))slot=0;if(slot<0)return false;ItemStack one=held.copy();one.stackSize=1;items[slot]=one;if(!player.capabilities.isCreativeMode){held.stackSize--;if(held.stackSize<=0)player.inventory.setInventorySlotContents(player.inventory.currentItem,null);}growTicks=0;modelRotation=worldObj.rand.nextInt(4);markDirty();worldObj.markBlockForUpdate(xCoord,yCoord,zCoord);return true;}
 public boolean cutTree(){if(worldObj==null||worldObj.isRemote||!hasSoil()||!hasSapling()||growTicks<requiredTicks)return false;TreeRegistry.Tree tree=TreeRegistry.get(saplingMeta());if(tree==null)return false;ItemStack log=new ItemStack(tree.log,1,tree.logMeta);if(!addOutput(log))return false;if(worldObj.rand.nextFloat()<.05f)addOutput(new ItemStack(Blocks.sapling,1,tree.meta));for(int i=0;i<3;i++)if(worldObj.rand.nextFloat()<.2f)addOutput(new ItemStack(Items.stick));growTicks=0;modelRotation=worldObj.rand.nextInt(4);markDirty();worldObj.markBlockForUpdate(xCoord,yCoord,zCoord);return true;}
 private boolean addOutput(ItemStack s){for(int i=6;i<12;i++){ItemStack a=items[i];if(a!=null&&a.isItemEqual(s)&&ItemStack.areItemStackTagsEqual(a,s)&&a.stackSize<a.getMaxStackSize()){a.stackSize++;markDirty();return true;}}for(int i=6;i<12;i++)if(items[i]==null){items[i]=s.copy();markDirty();return true;}return false;}
 public void dropContents(){for(int i=0;i<items.length;i++){if(items[i]!=null){EntityItem entity=new EntityItem(worldObj,xCoord+.5,yCoord+.5,zCoord+.5,items[i].copy());worldObj.spawnEntityInWorld(entity);items[i]=null;}}}
 @Override public void readFromNBT(NBTTagCompound tag){super.readFromNBT(tag);growTicks=tag.getInteger("growTicks");requiredTicks=tag.getInteger("requiredTicks");modelRotation=tag.getInteger("modelRotation");items=new ItemStack[12];NBTTagList list=tag.getTagList("Items",10);for(int i=0;i<list.tagCount();i++){NBTTagCompound entry=list.getCompoundTagAt(i);int slot=entry.getByte("Slot")&255;if(slot<12)items[slot]=ItemStack.loadItemStackFromNBT(entry);}}
 @Override public void writeToNBT(NBTTagCompound tag){super.writeToNBT(tag);tag.setInteger("growTicks",growTicks);tag.setInteger("requiredTicks",requiredTicks);tag.setInteger("modelRotation",modelRotation);NBTTagList list=new NBTTagList();for(int i=0;i<12;i++)if(items[i]!=null){NBTTagCompound entry=new NBTTagCompound();entry.setByte("Slot",(byte)i);items[i].writeToNBT(entry);list.appendTag(entry);}tag.setTag("Items",list);}
 @Override public net.minecraft.network.Packet getDescriptionPacket(){NBTTagCompound tag=new NBTTagCompound();writeToNBT(tag);return new net.minecraft.network.play.server.S35PacketUpdateTileEntity(xCoord,yCoord,zCoord,1,tag);}
 @Override public void onDataPacket(net.minecraft.network.NetworkManager net,net.minecraft.network.play.server.S35PacketUpdateTileEntity pkt){readFromNBT(pkt.func_148857_g());}
 @Override public int getSizeInventory(){return items.length;}
 @Override public ItemStack getStackInSlot(int i){return items[i];}
 @Override public ItemStack decrStackSize(int i,int amount){if(items[i]==null)return null;ItemStack result;if(items[i].stackSize<=amount){result=items[i];items[i]=null;}else{result=items[i].splitStack(amount);if(items[i].stackSize==0)items[i]=null;}markDirty();return result;}
 @Override public ItemStack getStackInSlotOnClosing(int i){ItemStack s=items[i];items[i]=null;return s;}
 @Override public void setInventorySlotContents(int i,ItemStack stack){items[i]=stack;if(stack!=null&&stack.stackSize>getInventoryStackLimit())stack.stackSize=getInventoryStackLimit();markDirty();}
 @Override public String getInventoryName(){return "container.bonsaitrees3.bonsaipot";}
 @Override public boolean hasCustomInventoryName(){return false;}
 @Override public int getInventoryStackLimit(){return 64;}
 @Override public boolean isUseableByPlayer(EntityPlayer p){return worldObj.getTileEntity(xCoord,yCoord,zCoord)==this&&p.getDistanceSq(xCoord+.5,yCoord+.5,zCoord+.5)<=64;}
 @Override public void openInventory(){}
 @Override public void closeInventory(){}
 @Override public boolean isItemValidForSlot(int i,ItemStack stack){return i==0?TreeRegistry.isSapling(stack):i==1?TreeRegistry.isSoil(stack):false;}
}
