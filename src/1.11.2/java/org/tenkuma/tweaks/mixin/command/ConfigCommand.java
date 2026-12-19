package org.tenkuma.tweaks.mixin.command;

import com.mojang.realmsclient.gui.ChatFormatting;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.common.config.Property;
import org.tenkuma.tweaks.Config;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ConfigCommand implements ICommand {

    @Override
    public String getCommandName() {
        return "tfg";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/tfg <read|write|list>";
    }

    @Override
    public List<String> getCommandAliases() {
        return Collections.emptyList();
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {
        if (args.length == 0) {
            sender.addChatMessage(new TextComponentString(String.format("Changes configuration for Tweaks mod\nUsage: %s", getCommandUsage(sender))));
            return;
        }

        switch (args[0].toLowerCase()) {
            case "read": {
                String prop = readProperty(args[1]);
                if (prop == null) {
                    sender.addChatMessage(new TextComponentString("No value"));
                    break;
                }
                sender.addChatMessage(new TextComponentString(prop));
                break;
            }

            case "write": {
                String[] value = Arrays.copyOfRange(args, 1, args.length);
                sender.addChatMessage(new TextComponentString(writeProperty(value)));
                break;
            }

            case "list": {
                String[] value = Arrays.copyOfRange(args, 1, args.length);
                sender.addChatMessage(new TextComponentString(list(value)));
                break;
            }

            default: {
                sender.addChatMessage(new TextComponentString(String.format("Changes configuration for Tweaks mod\nUsage: %s", getCommandUsage(sender))));
            }
        }
    }

    @Override
    public boolean checkPermission(MinecraftServer server, ICommandSender sender) {
        return sender.canCommandSenderUseCommand(2, "");
    }

    @Override
    public List<String> getTabCompletionOptions(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos pos) {
        return Collections.emptyList();
    }

    @Override
    public boolean isUsernameIndex(String[] args, int index) {
        return false;
    }

    @Override
    public int compareTo(ICommand iCommand) {
        return 0;
    }

    String[] splitCategoryKey(String arg) {
        String[] splitArg = arg.split("\\.");
        String key = splitArg[splitArg.length - 1];
        String catergory = Arrays.stream(splitArg)
                .limit(splitArg.length - 1)
                .collect(Collectors.joining(".")
                );

        return new String[]{catergory, key};
    }

    String readProperty(String arg) {
        String[] split = splitCategoryKey(arg);
        String category = split[0], key = split[1];

        if (!Config.CFG.hasKey(category, key)) {
            return null;
        }

        Property prop = Config.CFG.getCategory(category).get(key);
        return prop.getString();
    }

    String writeProperty(String[] args) {
        if (args.length < 2) return "Usage: /tfg write <category.key> <value>";

        String[] split = splitCategoryKey(args[0]);
        String category = split[0], key = split[1];
        String rawValue = args[1];

        if (key.isEmpty()) return ChatFormatting.YELLOW + "Keys are in the following format: categoryName.keyName!";
        if (!Config.CFG.hasKey(category, key)) return ChatFormatting.RED + String.format("No such key %s under %s!", key, category);

        Property prop = Config.CFG.getCategory(category).get(key);

        try {
            switch (prop.getType()) {
                case BOOLEAN:
                    if (!"true".equalsIgnoreCase(rawValue) && !"false".equalsIgnoreCase(rawValue)) {
                        return ChatFormatting.RED + "Expected true or false";
                    }
                    prop.setValue(Boolean.parseBoolean(rawValue));
                    break;
                case INTEGER:
                    prop.setValue(Integer.parseInt(rawValue));
                    break;
                case DOUBLE:
                    prop.setValue(Double.parseDouble(rawValue));
                    break;
                case STRING:
                    prop.setValue(rawValue);
                    break;
                default:
                    return ChatFormatting.RED + "Unsupported type: ";
            }
        } catch (Exception e) {
            return e.getMessage();
        }

        if (Config.CFG.hasChanged()) {
            Config.CFG.save();
        }

        Config.sync();

        return "Success.";
    }

    String list(String[] args) {
        if (args.length == 0) {
            return "All categories: "
                    + String.join(", ", Config.CFG.getCategoryNames())
                    + ChatFormatting.GRAY
                    + ".\nUse '/tfg list [category]' to get a list of properties!";
        }

        if (!Config.CFG.hasCategory(args[0])) return String.format("No such category '%s'!", args[0]);

        return ChatFormatting.BOLD
                + String.format("All properties inside '%s': ", args[0])
                + ChatFormatting.RESET
                + Config.CFG.getCategory(args[0]).keySet().stream().map(
                        key ->
                                "\n    - "
                                + ChatFormatting.ITALIC
                                + key
                                + String.format(
                                        " %s[%s]",
                                        ChatFormatting.RESET,
                                        Config.CFG.getCategory(args[0]).get(key).getType().toString()
                                )
                                + ChatFormatting.RESET
                                + String.format(
                                        "\n        %s%s",
                                        ChatFormatting.GRAY,
                                        Config.CFG.getCategory(args[0]).get(key).getString()
                                )
                ).collect(Collectors.joining(""));
    }
}