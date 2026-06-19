package net.tattieverb.oaesm.util;

import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.village.TradeOffer;
import net.tattieverb.oaesm.block.ModBlocks;
import net.tattieverb.oaesm.item.ModItems;

public class ModCustomTrades {
    public static void registerCustomTrades(){

        TradeOfferHelper.registerWanderingTraderOffers(1,
                factories -> {
            factories.add((entity, random) -> new TradeOffer(
                    new ItemStack(ModItems.OATS, 4),
                    new ItemStack(ModItems.TSCONE, 1),
                    3, 12, 0.075f));
                });

        TradeOfferHelper.registerWanderingTraderOffers(1,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(ModBlocks.THISTLE, 4),
                            new ItemStack(ModBlocks.HEATHER, 4),
                            5, 12, 0.075f));
                });
    }
}
