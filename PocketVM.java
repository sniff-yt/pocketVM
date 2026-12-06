package com.darkplayz.pocketvm;
import net.fabricmc.api.ModInitializer;
import net.minecraft.block.Block;
import net.minecraft.block.Material;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;
public class PocketVM implements ModInitializer {
 public static final String MOD_ID="pocketvm";
 public static final Block COMPUTER=new ComputerBlock(Block.Settings.of(Material.METAL).strength(3.0f,6.0f));
 public void onInitialize(){
  Registry.register(Registry.BLOCK,new Identifier(MOD_ID,"computer"),COMPUTER);
  Registry.register(Registry.ITEM,new Identifier(MOD_ID,"computer"),new BlockItem(COMPUTER,new Item.Settings().group(net.minecraft.item.ItemGroup.DECORATIONS)));
 }
}
