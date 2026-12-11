package net.durtle02.greygoo;

import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.durtle02.greygoo.blocks.PurpleGoo;


public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(GreyGoo.MODID);

    public static final DeferredBlock<PurpleGoo> PURPLE_GOO = BLOCKS.register("purple_goo", PurpleGoo::new); // Registering the block

}
