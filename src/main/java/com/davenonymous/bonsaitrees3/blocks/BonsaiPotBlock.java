package com.davenonymous.bonsaitrees3.blocks;
import com.davenonymous.bonsaitrees3.BonsaiTrees3;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.Block;
public class BonsaiPotBlock extends BlockContainer {
 public BonsaiPotBlock(){super(Material.rock);setBlockName("bonsaipot");setBlockTextureName("minecraft:brick");setHardness(2f);setHarvestLevel("pickaxe",1);setCreativeTab(CreativeTabs.tabDecorations);setBlockBounds(.065f,.005f,.065f,.935f,.185f,.935f);}
 @Override public TileEntity createNewTileEntity(World w,int meta){return new BonsaiPotBlockEntity();}
 @Override public boolean isOpaqueCube(){return false;}
 @Override public boolean renderAsNormalBlock(){return false;}
 @Override public int getRenderType(){return 0;}
 @Override public boolean onBlockActivated(World w,int x,int y,int z,EntityPlayer p,int side,float hx,float hy,float hz){
  if(w.isRemote)return true;
  TileEntity te=w.getTileEntity(x,y,z);
  if(!(te instanceof BonsaiPotBlockEntity))return false;
  BonsaiPotBlockEntity pot=(BonsaiPotBlockEntity)te;
  if(p.isSneaking())return false;
  if(pot.insertHeld(p))return true;
  p.openGui(BonsaiTrees3.instance,0,w,x,y,z);return true;
 }
 @Override public void breakBlock(World w,int x,int y,int z,Block old,int meta){
  TileEntity te=w.getTileEntity(x,y,z);
  if(!w.isRemote && te instanceof BonsaiPotBlockEntity)((BonsaiPotBlockEntity)te).dropContents();
  super.breakBlock(w,x,y,z,old,meta);
 }
}
