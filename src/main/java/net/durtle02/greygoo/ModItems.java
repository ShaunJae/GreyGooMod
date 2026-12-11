package net.durtle02.greygoo;

import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.item.BlockItem;


public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(GreyGoo.MODID);

    public static final DeferredItem<BlockItem> PURPLE_GOO_ITEM = ITEMS.registerSimpleBlockItem("purple_goo", ModBlocks.PURPLE_GOO);

}
