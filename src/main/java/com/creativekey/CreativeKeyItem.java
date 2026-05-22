package com.creativekey;

import net.minecraft.server.level.ServerPlayer;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;

import net.minecraft.world.entity.player.Player;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;

public class CreativeKeyItem extends Item {

    private final int seconds;

    public CreativeKeyItem(Properties properties, int seconds) {

        super(properties);

        this.seconds = seconds;
    }

    public InteractionResult use(Level level, Player player, InteractionHand hand) {

        if (!level.isClientSide()) {

            if (player instanceof ServerPlayer serverPlayer) {

                GameType oldGameMode =
                        serverPlayer.gameMode.getGameModeForPlayer();

                serverPlayer.setGameMode(GameType.CREATIVE);

                ItemStack stack =
                        player.getItemInHand(hand);

                stack.shrink(1);

                new Thread(() -> {

                    try {

                        Thread.sleep(seconds * 1000L);

                    } catch (InterruptedException e) {

                        e.printStackTrace();
                    }

                    if (serverPlayer.isAlive()) {

                        serverPlayer.setGameMode(oldGameMode);
                    }

                }).start();
            }
        }

        return InteractionResult.SUCCESS;
    }
}