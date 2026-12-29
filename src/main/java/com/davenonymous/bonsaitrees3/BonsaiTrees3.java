package com.davenonymous.bonsaitrees3;
import com.davenonymous.bonsaitrees3.blocks.*;
import com.davenonymous.bonsaitrees3.client.ClientProxy;
import com.davenonymous.bonsaitrees3.registry.TreeRegistry;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.event.*;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
@Mod(modid=BonsaiTrees3.MODID,name="Bonsai Trees Legacy",version="0.1.0-alpha")
public class BonsaiTrees3 {
 public static final String MODID="bonsaitrees3";
 @Mod.Instance(MODID) public static BonsaiTrees3 instance;
 @SidedProxy(clientSide="com.davenonymous.bonsaitrees3.client.ClientProxy",serverSide="com.davenonymous.bonsaitrees3.client.CommonProxy") public static com.davenonymous.bonsaitrees3.client.CommonProxy proxy;
 public static BonsaiPotBlock pot;
 @EventHandler public void preInit(FMLPreInitializationEvent event) {
  pot=new BonsaiPotBlock();GameRegistry.registerBlock(pot,"bonsaipot");
  GameRegistry.registerTileEntity(BonsaiPotBlockEntity.class,"bonsaitrees3:bonsaipot");
  NetworkRegistry.INSTANCE.registerGuiHandler(instance,proxy);
  proxy.registerRenderers();
 }
 @EventHandler public void init(FMLInitializationEvent event) {
  TreeRegistry.init();
  GameRegistry.addRecipe(new ItemStack(pot),"B B","BBB",'B',Items.brick);
 }
}
