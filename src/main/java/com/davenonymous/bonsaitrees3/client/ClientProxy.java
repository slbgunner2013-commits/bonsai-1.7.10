package com.davenonymous.bonsaitrees3.client;
import com.davenonymous.bonsaitrees3.blocks.*;
import cpw.mods.fml.client.registry.ClientRegistry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
public class ClientProxy extends CommonProxy {
 public void registerRenderers(){ClientRegistry.bindTileEntitySpecialRenderer(BonsaiPotBlockEntity.class,new BonsaiPotRenderer());}
 public Object getClientGuiElement(int id,EntityPlayer p,World w,int x,int y,int z){return w.getTileEntity(x,y,z) instanceof BonsaiPotBlockEntity?new BonsaiPotScreen(new BonsaiPotContainer(p.inventory,(BonsaiPotBlockEntity)w.getTileEntity(x,y,z))):null;}
}
