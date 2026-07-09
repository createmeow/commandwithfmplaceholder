package dev.createmeow.cowfmpe.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import tallestred.numismaticoverhaul.cap.CurrencyHolder;
import tallestred.numismaticoverhaul.currency.Currency;

import java.util.Collection;

public class NumismaticOverhaulCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        LiteralArgumentBuilder<CommandSourceStack> command = Commands.literal("numismaticoverhaul")
                .requires(source -> source.hasPermission(2))
                .then(Commands.argument("targets", EntityArgument.players())
                        .then(Commands.argument("modifyType", StringArgumentType.word())
                                .suggests((ctx, builder) -> {
                                    builder.suggest("add");
                                    builder.suggest("rm");
                                    builder.suggest("set");
                                    return builder.buildFuture();
                                })
                                .then(Commands.argument("currencyType", StringArgumentType.word())
                                        .suggests((ctx, builder) -> {
                                            builder.suggest("bronze");
                                            builder.suggest("silver");
                                            builder.suggest("gold");
                                            return builder.buildFuture();
                                        })
                                        .then(Commands.argument("value", IntegerArgumentType.integer(0))
                                                .executes(ctx -> execute(ctx.getSource(),
                                                        EntityArgument.getPlayers(ctx, "targets"),
                                                        StringArgumentType.getString(ctx, "modifyType"),
                                                        StringArgumentType.getString(ctx, "currencyType"),
                                                        IntegerArgumentType.getInteger(ctx, "value")))))));

        dispatcher.register(command);
    }

    private static int execute(CommandSourceStack source, Collection<ServerPlayer> targets, String modifyType, String currencyType, int value) {
        Currency currency = switch (currencyType) {
            case "bronze" -> Currency.BRONZE;
            case "silver" -> Currency.SILVER;
            case "gold" -> Currency.GOLD;
            default -> null;
        };
        if (currency == null) {
            source.sendFailure(Component.literal("Invalid currency type: " + currencyType));
            return 0;
        }

        long rawValue = currency.getRawValue(value);

        for (ServerPlayer player : targets) {
            long current = CurrencyHolder.getValue(player);
            switch (modifyType) {
                case "set" -> CurrencyHolder.setValue(player, rawValue);
                case "add" -> CurrencyHolder.setValue(player, current + rawValue);
                case "rm" -> CurrencyHolder.setValue(player, Math.max(0, current - rawValue));
            }
        }
        source.sendSuccess(() -> Component.literal("Modified " + currencyType + " currency for " + targets.size() + " players"), true);
        return targets.size();
    }
}