package com.eashweaver.plugin.votepass.game.command;

import com.eashweaver.plugin.votepass.core.command.VotePassCommand;
import com.eashweaver.plugin.votepass.game.command.admin.*;
import com.eashweaver.plugin.votepass.game.command.admin.user.UserAddCommand;
import com.eashweaver.plugin.votepass.game.command.admin.user.UserListCommand;
import com.eashweaver.plugin.votepass.game.command.admin.user.UserRemoveCommand;
import com.eashweaver.plugin.votepass.game.command.user.AbstainCommand;
import com.eashweaver.plugin.votepass.game.command.user.HandleCommand;
import com.eashweaver.plugin.votepass.game.command.user.RequestsCommand;
import com.eashweaver.plugin.votepass.game.conf.PluginMessages;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public class MainCommand extends VotePassCommand {

    public MainCommand(@NotNull JavaPlugin plugin) {
        super(plugin);

        registerSubCommand(new RequestsCommand(this, "requests", "request"));
        registerSubCommand(new HandleCommand(this, "handle"));
        registerSubCommand(new AbstainCommand(this, "abstain", "abstained"));

        registerSubCommand(new ManageCommand(this, "manage"));
        registerSubCommand(new VerifyCommand(this, "verify"));
        registerSubCommand(new MigrateCommand(this, "migrate"));
        registerSubCommand(new SyncCommand(this, "sync"));
        registerSubCommand(new ReloadCommand(this, "reload"));

        registerSubCommand(new UserListCommand(this, "list"));
        registerSubCommand(new UserAddCommand(this, "add"));
        registerSubCommand(new UserRemoveCommand(this, "remove"));

    }

    @Override
    public Void noArgs(CommandSender sender) {
        PluginMessages.COMMAND.USER.sendTo(sender);
        if (sender.hasPermission("votepass.admin")) {
            PluginMessages.COMMAND.ADMIN.sendTo(sender);
        }
        return null;
    }

}
