package com.enderdevelopment.frontierarmory;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("armory").executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal(
                            "Frontier Armory: field carbine, recon drone, armored transport, countermeasure beacon, and command radio."), false);
                    return Command.SINGLE_SUCCESS;
                })));
    }
}
