package com.davenonymous.bonsaitrees3.client;
import com.davenonymous.bonsaitrees3.blocks.BonsaiPotBlockEntity;
import com.davenonymous.bonsaitrees3.registry.TreeRegistry;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import org.lwjgl.opengl.GL11;
public class BonsaiPotRenderer extends TileEntitySpecialRenderer {
 public void renderTileEntityAt(TileEntity tile,double x,double y,double z,float partial){
  if(!(tile instanceof BonsaiPotBlockEntity))return;
  BonsaiPotBlockEntity pot=(BonsaiPotBlockEntity)tile;
  if(!pot.hasSapling()||!pot.hasSoil())return;
  TreeRegistry.Tree tree=TreeRegistry.get(pot.saplingMeta());if(tree==null)return;
  double progress=pot.getProgress(partial);if(progress<=0)return;
  GL11.glPushMatrix();GL11.glTranslated(x+.5,y+.13,z+.5);GL11.glRotatef(pot.modelRotation*90,0,1,0);
  float scale=(float)(Math.max(.01,progress)*.14);GL11.glScalef(scale,scale,scale);
  bindTexture(TextureMap.locationBlocksTexture);RenderBlocks rb=new RenderBlocks();
  for(int yy=0;yy<4;yy++)cube(rb,tree.log,tree.logMeta,-.5,yy,-.5);
  for(int yy=3;yy<=5;yy++)for(int xx=-2;xx<=2;xx++)for(int zz=-2;zz<=2;zz++)if(Math.abs(xx)+Math.abs(zz)<=(yy==5?2:4))cube(rb,tree.leaves,tree.leafMeta,xx-.5,yy,zz-.5);
  GL11.glPopMatrix();
 }
 private void cube(RenderBlocks rb,Block b,int meta,double x,double y,double z){GL11.glPushMatrix();GL11.glTranslated(x,y,z);rb.renderBlockAsItem(b,meta,1);GL11.glPopMatrix();}
}
