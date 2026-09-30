package br.com.finalcraft.finalchat.common.commands;

import br.com.finalcraft.evernifecore.api.common.commandsender.FCommandSender;
import br.com.finalcraft.evernifecore.api.common.player.FPlayer;
import br.com.finalcraft.evernifecore.commands.finalcmd.annotations.Arg;
import br.com.finalcraft.evernifecore.commands.finalcmd.annotations.FinalCMD;
import br.com.finalcraft.evernifecore.config.uuids.UUIDsController;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginManager;
import br.com.finalcraft.evernifecore.locale.FCLocale;
import br.com.finalcraft.evernifecore.locale.LocaleMessage;
import br.com.finalcraft.evernifecore.locale.LocaleType;
import br.com.finalcraft.evernifecore.playerdata.PlayerData;
import br.com.finalcraft.evernifecore.util.FCColorUtil;
import br.com.finalcraft.finalchat.common.FinalChat;
import br.com.finalcraft.finalchat.common.PermissionNodes;
import br.com.finalcraft.finalchat.common.config.data.IgnoreData;
import br.com.finalcraft.finalchat.common.util.IgnoreUtil;
import br.com.finalcraft.finalchat.common.util.messages.SpyMessage;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@FinalCMD(
        aliases = {"finalchat", "chat"},
        helpHeader = "§6(  §a§lFinalChat§e  §6)§m"
)
public class CoreCommand {

    @FCLocale(lang = LocaleType.EN_US, text = "§6§l ▶ §aChatSpy Status: ${spy_status}")
    public static LocaleMessage CHAT_SPY_STATUS;

    @FCLocale(lang = LocaleType.PT_BR, text = "§6§l ▶ §aChatSpy Ativado!")
    public static LocaleMessage CHAT_SPY_ENABLED;

    @FCLocale(lang = LocaleType.PT_BR, text = "§6§l ▶ §eChatSpy Desativado!")
    public static LocaleMessage CHAT_SPY_DISABLED;

    @FinalCMD.SubCMD(
            subcmd = "spy",
            permission = PermissionNodes.COMMAND_SPY
    )
    public void spy(FPlayer player, @Arg("[ON|OFF]") String operation, @Arg("[color]") String color) {

        if (operation == null) {
            CHAT_SPY_STATUS
                    .addPlaceholder("spy_status", SpyMessage.isSpying(player) ? "§aAtivado" : "§cDesativado")
                    .send(player);
            return;
        }

        if (color == null) {
            color = "§7";
        }

        color = FCColorUtil.colorfy(color);

        switch (operation.toLowerCase()) {
            case "on":
                CHAT_SPY_ENABLED.send(player);
                SpyMessage.changeSpyState(player, color, true);
                return;
            case "off":
                CHAT_SPY_DISABLED.send(player);
                SpyMessage.changeSpyState(player, color, false);
                return;
        }
    }


    @FinalCMD.SubCMD(
            subcmd = "reload",
            permission = PermissionNodes.COMMAND_RELOAD
    )
    public void reload(FCommandSender sender) {
        ECPluginManager.reloadPlugin(sender, FinalChat.get().getPluginData());
    }

    @FCLocale(lang = LocaleType.PT_BR, text = "§6§l ▶ §aVocê agora ignora §e${player}§a.")
    @FCLocale(lang = LocaleType.EN_US, text = "§6§l ▶ §aYou are now ignoring §e${player}§a.")
    public static LocaleMessage IGNORE_ADDED;

    @FCLocale(lang = LocaleType.PT_BR, text = "§6§l ▶ §aVocê não ignora mais §e${player}§a.")
    @FCLocale(lang = LocaleType.EN_US, text = "§6§l ▶ §aYou are no longer ignoring §e${player}§a.")
    public static LocaleMessage IGNORE_REMOVED;

    @FCLocale(lang = LocaleType.PT_BR, text = "§4§l ▶ §cVocê não pode ignorar a si mesmo!")
    @FCLocale(lang = LocaleType.EN_US, text = "§4§l ▶ §cYou cannot ignore yourself!")
    public static LocaleMessage IGNORE_SELF;

    @FCLocale(lang = LocaleType.PT_BR, text = "§6§l ▶ §aVocê ignora: §e${players}")
    @FCLocale(lang = LocaleType.EN_US, text = "§6§l ▶ §aYou are ignoring: §e${players}")
    public static LocaleMessage IGNORE_LIST;

    @FCLocale(lang = LocaleType.PT_BR, text = "§6§l ▶ §aVocê não ignora ninguém.")
    @FCLocale(lang = LocaleType.EN_US, text = "§6§l ▶ §aYou are not ignoring anyone.")
    public static LocaleMessage IGNORE_LIST_EMPTY;

    @FCLocale(lang = LocaleType.PT_BR, text = "§4§l ▶ §cOutro plugin cuida dos ignorados neste servidor: use o §e/ignore§c dele.")
    @FCLocale(lang = LocaleType.EN_US, text = "§4§l ▶ §cAnother plugin handles ignores on this server: use its §e/ignore§c command.")
    public static LocaleMessage IGNORE_MANAGED_ELSEWHERE;

    /** Toggles {@code target} in the sender's own ignore list, or lists it when no player is given. */
    @FinalCMD.SubCMD(
            subcmd = "ignore",
            permission = PermissionNodes.COMMAND_IGNORE
    )
    public void ignore(FPlayer player, IgnoreData ignoreData, @Arg("[player]") PlayerData target) {
        //Another plugin's list answers the core, so a change here would never be heard
        if (IgnoreUtil.hasSource()) {
            IGNORE_MANAGED_ELSEWHERE.send(player);
            return;
        }

        if (target == null) {
            Set<UUID> ignored = ignoreData.getIgnored();
            if (ignored.isEmpty()) {
                IGNORE_LIST_EMPTY.send(player);
                return;
            }
            IGNORE_LIST
                    .addPlaceholder("players", ignored.stream().map(CoreCommand::displayName).collect(Collectors.joining(", ")))
                    .send(player);
            return;
        }

        if (target.getUniqueId().equals(player.getUniqueId())) {
            IGNORE_SELF.send(player);
            return;
        }

        if (ignoreData.unignore(target.getUniqueId())) {
            IGNORE_REMOVED.addPlaceholder("player", target.getName()).send(player);
        } else {
            ignoreData.ignore(target.getUniqueId());
            IGNORE_ADDED.addPlaceholder("player", target.getName()).send(player);
        }
    }

    private static String displayName(UUID uuid) {
        String name = UUIDsController.getNameFromUUID(uuid);
        return name != null ? name : uuid.toString();
    }
}
