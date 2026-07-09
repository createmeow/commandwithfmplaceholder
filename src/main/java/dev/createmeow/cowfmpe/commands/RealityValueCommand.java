package dev.createmeow.cowfmpe.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.anye.mc.reality_value.cap.PlayerExCap;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.Collection;

public class RealityValueCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        LiteralArgumentBuilder<CommandSourceStack> command = Commands.literal("realityvalue")
                .requires(source -> source.hasPermission(2))
                .then(Commands.argument("targets", EntityArgument.players())
                        .then(Commands.argument("modifyType", StringArgumentType.word())
                                .suggests((ctx, builder) -> {
                                    builder.suggest("add");
                                    builder.suggest("rm");
                                    builder.suggest("set");
                                    return builder.buildFuture();
                                })
                                .then(Commands.argument("targetType", StringArgumentType.word())
                                        .suggests((ctx, builder) -> {
                                            builder.suggest("health");
                                            builder.suggest("sanity");
                                            return builder.buildFuture();
                                        })
                                        .then(Commands.argument("value", IntegerArgumentType.integer(0, 20))
                                                .executes(ctx -> execute(ctx.getSource(),
                                                        EntityArgument.getPlayers(ctx, "targets"),
                                                        StringArgumentType.getString(ctx, "modifyType"),
                                                        StringArgumentType.getString(ctx, "targetType"),
                                                        IntegerArgumentType.getInteger(ctx, "value")))))));

        dispatcher.register(command);
    }

    private static int execute(CommandSourceStack source, Collection<ServerPlayer> targets, String modifyType, String targetType, int value) {
        for (ServerPlayer player : targets) {
            PlayerExCap cap = PlayerExCap.get(player);
            switch (modifyType) {
                case "set" -> {
                    if ("health".equals(targetType)) cap.setHealth(value, player);
                    else if ("sanity".equals(targetType)) cap.setSanity(value, player);
                }
                case "add" -> {
                    if ("health".equals(targetType)) cap.addHealth(value, player);
                    else if ("sanity".equals(targetType)) cap.addSanity(value, player);
                }
                case "rm" -> {
                    if ("health".equals(targetType)) cap.addHealth(-value, player);
                    else if ("sanity".equals(targetType)) cap.addSanity(-value, player);
                }
            }
        }
        source.sendSuccess(() -> Component.literal("Modified " + targetType + " for " + targets.size() + " players"), true);
        return targets.size();
    }
}