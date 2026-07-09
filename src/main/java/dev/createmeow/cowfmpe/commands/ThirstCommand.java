package dev.createmeow.cowfmpe.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.ghen.thirst.foundation.common.capability.IThirst;
import dev.ghen.thirst.foundation.common.capability.ModAttachment;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.Collection;

public class ThirstCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        LiteralArgumentBuilder<CommandSourceStack> command = Commands.literal("thirst")
                .requires(source -> source.hasPermission(2))
                .then(Commands.argument("targets", EntityArgument.players())
                        .then(Commands.literal("add")
                                .then(Commands.argument("value", IntegerArgumentType.integer(0, 20))
                                        .executes(ctx -> execute(ctx.getSource(), EntityArgument.getPlayers(ctx, "targets"),
                                                IntegerArgumentType.getInteger(ctx, "value"), Operation.ADD))))
                        .then(Commands.literal("rm")
                                .then(Commands.argument("value", IntegerArgumentType.integer(0, 20))
                                        .executes(ctx -> execute(ctx.getSource(), EntityArgument.getPlayers(ctx, "targets"),
                                                -IntegerArgumentType.getInteger(ctx, "value"), Operation.ADD))))
                        .then(Commands.literal("set")
                                .then(Commands.argument("value", IntegerArgumentType.integer(0, 20))
                                        .executes(ctx -> execute(ctx.getSource(), EntityArgument.getPlayers(ctx, "targets"),
                                                IntegerArgumentType.getInteger(ctx, "value"), Operation.SET)))));

        dispatcher.register(command);
    }

    private static int execute(CommandSourceStack source, Collection<ServerPlayer> targets, int value, Operation op) {
        for (ServerPlayer player : targets) {
            IThirst thirst = player.getData(ModAttachment.PLAYER_THIRST);
            switch (op) {
                case SET -> thirst.setThirst(value);
                case ADD -> thirst.setThirst(Math.max(0, Math.min(20, thirst.getThirst() + value)));
            }
        }
        source.sendSuccess(() -> Component.literal("Modified thirst for " + targets.size() + " players"), true);
        return targets.size();
    }

    private enum Operation { SET, ADD }
}