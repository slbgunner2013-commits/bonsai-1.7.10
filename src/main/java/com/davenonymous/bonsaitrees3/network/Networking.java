package com.davenonymous.bonsaitrees3.network;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import cpw.mods.fml.relauncher.Side;
public final class Networking {
 public static final SimpleNetworkWrapper CHANNEL=NetworkRegistry.INSTANCE.newSimpleChannel("bonsaitrees3");
 public static void register(){CHANNEL.registerMessage(CutBonsaiPacket.Handler.class,CutBonsaiPacket.class,0,Side.SERVER);}
}
