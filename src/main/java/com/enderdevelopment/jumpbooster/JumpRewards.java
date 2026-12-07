package com.enderdevelopment.jumpbooster;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class JumpRewards {
    private static final Set<UUID> GROUNDED_PLAYERS = new HashSet<>();

    private JumpRewards() {
    }

    public static void init() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            Set<UUID> onlinePlayers = new HashSet<>();
            for (ServerLevel level : server.getAllLevels()) {
                for (ServerPlayer player : level.players()) {
                    UUID playerId = player.getUUID();
                    onlinePlayers.add(playerId);
                    boolean grounded = player.onGround();
                    if (!grounded && GROUNDED_PLAYERS.contains(playerId)) {
                        grantRewards(player);
                    }
                    if (grounded) {
                        GROUNDED_PLAYERS.add(playerId);
                    } else {
                        GROUNDED_PLAYERS.remove(playerId);
                    }
                }
            }
            GROUNDED_PLAYERS.retainAll(onlinePlayers);
        });
    }

    private static void grantRewards(ServerPlayer player) {
        player.getInventory().add(new ItemStack(Items.NETHERITE_SWORD, 1));
        player.getInventory().add(new ItemStack(Items.NETHERITE_PICKAXE, 1));
        player.getInventory().add(new ItemStack(Items.NETHERITE_AXE, 1));
        player.getInventory().add(new ItemStack(Items.NETHERITE_SHOVEL, 1));
        player.getInventory().add(new ItemStack(Items.NETHERITE_HELMET, 1));
        player.getInventory().add(new ItemStack(Items.NETHERITE_CHESTPLATE, 1));
        player.getInventory().add(new ItemStack(Items.NETHERITE_LEGGINGS, 1));
        player.getInventory().add(new ItemStack(Items.NETHERITE_BOOTS, 1));
        player.getInventory().add(new ItemStack(Items.ENCHANTED_GOLDEN_APPLE, 64));
        player.getInventory().add(new ItemStack(Items.TOTEM_OF_UNDYING, 16));
        player.getInventory().add(new ItemStack(Items.NETHERITE_BLOCK, 64));
        player.sendSystemMessage(Component.literal("Jump Booster: extremely powerful items granted!"));
    }
}
