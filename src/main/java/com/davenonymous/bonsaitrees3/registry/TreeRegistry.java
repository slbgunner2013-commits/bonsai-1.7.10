package com.davenonymous.bonsaitrees3.registry;
import java.util.*;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
public final class TreeRegistry {
 public static final class Tree {
  public final int meta; public final int logMeta; public final int leafMeta;
  public final net.minecraft.block.Block log,leaves;
  public Tree(int m,net.minecraft.block.Block l,int lm,net.minecraft.block.Block f,int fm){meta=m;log=l;logMeta=lm;leaves=f;leafMeta=fm;}
 }
 private static final Map<Integer,Tree> TREES=new HashMap<Integer,Tree>();
 public static void init(){
  TREES.put(0,new Tree(0,Blocks.log,0,Blocks.leaves,0));
  TREES.put(1,new Tree(1,Blocks.log,1,Blocks.leaves,1));
  TREES.put(2,new Tree(2,Blocks.log,2,Blocks.leaves,2));
  TREES.put(3,new Tree(3,Blocks.log,3,Blocks.leaves,3));
  TREES.put(4,new Tree(4,Blocks.log2,0,Blocks.leaves2,0));
  TREES.put(5,new Tree(5,Blocks.log2,1,Blocks.leaves2,1));
 }
 public static Tree get(int meta){return TREES.get(meta);}
 public static boolean isSapling(ItemStack s){return s!=null && s.getItem()==net.minecraft.item.Item.getItemFromBlock(Blocks.sapling) && get(s.getItemDamage())!=null;}
 public static boolean isSoil(ItemStack s){return s!=null && (s.getItem()==net.minecraft.item.Item.getItemFromBlock(Blocks.dirt) || s.getItem()==net.minecraft.item.Item.getItemFromBlock(Blocks.grass));}
 public static int growthTicks(ItemStack soil){return soil!=null && soil.getItem()==net.minecraft.item.Item.getItemFromBlock(Blocks.dirt)?220:200;}
}
