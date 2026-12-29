package com.davenonymous.bonsaitrees3.client;
import com.davenonymous.bonsaitrees3.blocks.*;
import cpw.mods.fml.common.network.IGuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
public class CommonProxy implements IGuiHandler {
 public void registerRenderers(){}
 public Object getServerGuiElement(int id,EntityPlayer p,World w,int x,int y,int z){return w.getTileEntity(x,y,z) instanceof BonsaiPotBlockEntity?new BonsaiPotContainer(p.inventory,(BonsaiPotBlockEntity)w.getTileEntity(x,y,z)):null;}
 public Object getClientGuiElement(int id,EntityPlayer p,World w,int x,int y,int z){return null;}
}
