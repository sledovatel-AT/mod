package com.example.guardian;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.bus.api.SubscribeEvent;
import net.minecraft.world.item.*;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

@Mod(GuardianMod.MODID)
public class GuardianMod {
    public static final String MODID = "guardian";
    
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    
    public static final DeferredItem<Item> GUARDIAN_SWORD = ITEMS.register("guardian_sword",
            () -> new SwordItem(Tiers.NETHERITE, 5, -2.4F, new Item.Properties()));
    
    public static final DeferredItem<Item> GUARDIAN_FLUTE = ITEMS.register("guardian_flute",
            () -> new Item(new Item.Properties().stacksTo(1)));

    public GuardianMod(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        NeoForge.EVENT_BUS.register(this);
    }
    
    @SubscribeEvent
    public void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        if (!player.level().isClientSide) {
            player.getInventory().add(GUARDIAN_SWORD.toStack());
            player.getInventory().add(GUARDIAN_FLUTE.toStack());
            player.sendSystemMessage(Component.literal("§6Стража благословляет тебя!"));
        }
    }
}
