package dev.createmeow.cowfmpe.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.momosoftworks.coldsweat.api.util.Temperature;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.Collection;

public class ColdSweatCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        LiteralArgumentBuilder<CommandSourceStack> command = Commands.literal("coldsweat")
                .requires(source -> source.hasPermission(2))
                .then(Commands.argument("targets", EntityArgument.players())
                        .then(Commands.literal("add")
                                .then(Commands.argument("value", IntegerArgumentType.integer(-100, 100))
                                        .executes(ctx -> execute(ctx.getSource(), EntityArgument.getPlayers(ctx, "targets"),
                                                IntegerArgumentType.getInteger(ctx, "value"), Operation.ADD))))
                        .then(Commands.literal("rm")
                                .then(Commands.argument("value", IntegerArgumentType.integer(-100, 100))
                                        .executes(ctx -> execute(ctx.getSource(), EntityArgument.getPlayers(ctx, "targets"),
                                                -IntegerArgumentType.getInteger(ctx, "value"), Operation.ADD))))
                        .then(Commands.literal("set")
                                .then(Commands.argument("value", IntegerArgumentType.integer(-100, 100))
                                        .executes(ctx -> execute(ctx.getSource(), EntityArgument.getPlayers(ctx, "targets"),
                                                IntegerArgumentType.getInteger(ctx, "value"), Operation.SET)))));

        dispatcher.register(command);
    }

    private static int execute(CommandSourceStack source, Collection<ServerPlayer> targets, int value, Operation op) {
        for (ServerPlayer player : targets) {
            switch (op) {
                case SET -> Temperature.set(player, Temperature.Trait.CORE, value);
                case ADD -> Temperature.add(player, Temperature.Trait.CORE, value);
            }
        }
        source.sendSuccess(() -> Component.literal("Modified body temperature for " + targets.size() + " players"), true);
        return targets.size();
    }

    private enum Operation { SET, ADD }
}