package com.sudocommand.mod;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.PlayerChatMessage;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import java.util.Collection;

@EventBusSubscriber(modid = SudoCommandMod.MOD_ID)
public class SudoCommand {

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        register(event.getDispatcher());
    }

    private static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("sudo")
                        .requires(source -> source.hasPermission(2))
                        .then(Commands.argument("targets", EntityArgument.players())
                                .then(Commands.argument("action", StringArgumentType.greedyString())
                                        .executes(SudoCommand::execute)))
        );
    }

    private static int execute(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException {
        CommandSourceStack source = ctx.getSource();
        MinecraftServer server = source.getServer();
        Collection<ServerPlayer> targets = EntityArgument.getPlayers(ctx, "targets");
        String action = StringArgumentType.getString(ctx, "action").trim();

        if (action.isEmpty()) {
            source.sendFailure(Component.literal("Nothing to execute."));
            return 0;
        }

        int count = 0;
        for (ServerPlayer target : targets) {
            if (action.startsWith("/")) {
                // Runs with the TARGET's own permission level; no elevation.
                // Failures (no permission / unknown command) are sent to the target.
                server.getCommands().performPrefixedCommand(target.createCommandSourceStack(), action);
            } else {
                PlayerChatMessage message = PlayerChatMessage.unsigned(target.getUUID(), action);
                server.getPlayerList().broadcastChatMessage(
                        message,
                        target,
                        ChatType.bind(ChatType.CHAT, target)
                );
            }
            count++;
        }

        final int finalCount = count;
        source.sendSuccess(() -> Component.literal("Sudo executed for " + finalCount + " player(s)"), false);
        return count;
    }
}
