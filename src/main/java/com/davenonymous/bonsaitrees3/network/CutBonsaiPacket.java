package com.davenonymous.bonsaitrees3.network;
import com.davenonymous.bonsaitrees3.blocks.BonsaiPotBlockEntity;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
public class CutBonsaiPacket implements IMessage {
 private int x,y,z;
 public CutBonsaiPacket(){}
 public CutBonsaiPacket(int x,int y,int z){this.x=x;this.y=y;this.z=z;}
 public void fromBytes(ByteBuf buf){x=buf.readInt();y=buf.readInt();z=buf.readInt();}
 public void toBytes(ByteBuf buf){buf.writeInt(x);buf.writeInt(y);buf.writeInt(z);}
 public static class Handler implements IMessageHandler<CutBonsaiPacket,IMessage> {
  public IMessage onMessage(CutBonsaiPacket msg,MessageContext ctx){
   // Forge 1.7.10 SimpleImpl server handlers run on the main game thread.
   EntityPlayerMP player=ctx.getServerHandler().playerEntity;
   if(player==null || player.openContainer==null || !(player.openContainer instanceof com.davenonymous.bonsaitrees3.blocks.BonsaiPotContainer))return null;
   com.davenonymous.bonsaitrees3.blocks.BonsaiPotContainer open=(com.davenonymous.bonsaitrees3.blocks.BonsaiPotContainer)player.openContainer;
   World world=player.worldObj;
   if(msg.y<0 || msg.y>=world.getActualHeight())return null;
   if(player.getDistanceSq(msg.x+.5,msg.y+.5,msg.z+.5)>64)return null;
   TileEntity te=world.getTileEntity(msg.x,msg.y,msg.z);
   if(te instanceof BonsaiPotBlockEntity && te==open.pot && open.canInteractWith(player))((BonsaiPotBlockEntity)te).cutTree();
   return null;
  }
 }
}
