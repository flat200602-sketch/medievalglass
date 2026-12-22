package com.example.medievalglass;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;

@Mod(MedievalGlass.ID)
public class MedievalGlass {
    public static final String ID = "medievalglass";
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ID);
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ID);
    private static final List<DeferredItem<?>> ALL = new ArrayList<>();

    static {
        add("diamond_leaded_glass");
        add("square_leaded_glass");
        add("arched_glass");
        add("stained_medieval_glass");

        TABS.register("main", () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.medievalglass"))
                .icon(() -> new ItemStack(ALL.get(0).get()))
                .displayItems((params, out) -> ALL.forEach(i -> out.accept(i.get())))
                .build());
    }

    private static void add(String name) {
        DeferredBlock<TransparentBlock> block = BLOCKS.register(name,
                () -> new TransparentBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));
        DeferredBlock<IronBarsBlock> pane = BLOCKS.register(name + "_pane",
                () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE)));
        ALL.add(ITEMS.registerSimpleBlockItem(block));
        ALL.add(ITEMS.registerSimpleBlockItem(pane));
    }

    public MedievalGlass(IEventBus bus) {
        BLOCKS.register(bus);
        ITEMS.register(bus);
        TABS.register(bus);
    }
}
