package org.tenkuma.tweaks.chat;

import com.google.gson.JsonParseException;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import org.apache.commons.io.input.ReversedLinesFileReader;
import org.tenkuma.tweaks.Config;
import org.tenkuma.tweaks.Tweaks;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

public class ChatEventHandler {
    String currentWorldID = null;
    boolean inWorld = false;
    File chatHistoryFolder = new File(Tweaks.configDirectory, "chat_history/");
    FileWriter writer = null;

    private void cleanup() {
        Tweaks.logger.info("Cleaning up chat history.");
        inWorld = false;
        currentWorldID = null;
        try {
            if (writer != null) writer.close();
        } catch (IOException e) {
            Tweaks.logger.warn("Could not close writer of chat history file.");
        }
        writer = null;
    }

    @SubscribeEvent
    public void onChatRecieved(ClientChatReceivedEvent event) {
        if (currentWorldID == null || writer == null)
            return;

        try {
            writer.write(ITextComponent.Serializer.componentToJson(event.getMessage()) + "\n");
        } catch (IOException e) {
            Tweaks.logger.warn("Could not write message to history.");
        }
    }

    @SubscribeEvent
    public void onDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        cleanup();
    }

    @SubscribeEvent
    public void captureWorld(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END)
            return;

        Minecraft mc = Minecraft.getMinecraft();

        if (mc.theWorld == null || mc.thePlayer == null) {
            inWorld = false;
            return;
        }

        if (!inWorld) {
            inWorld = true;
            String worldID = null;
            if (Config.useGlobalChatHistory) {
                worldID = "global_history";
            } else if (mc.getIntegratedServer() != null) {
                worldID = mc.getIntegratedServer().getFolderName();
            } else if (mc.getCurrentServerData() != null) {
                worldID = mc.getCurrentServerData().serverIP.toLowerCase();
            }

            if (!Objects.equals(currentWorldID, worldID) && mc.thePlayer != null) {
                currentWorldID = worldID;
                Tweaks.logger.info("Current world chat history ID is: " + currentWorldID);

                File currentHistoryFile = new File(chatHistoryFolder, currentWorldID + ".txt");

                if (!chatHistoryFolder.exists() && !chatHistoryFolder.mkdirs()) {
                    Tweaks.logger.warn("Could not create chat history folder: " + chatHistoryFolder);
                    return;
                }

                try {
                    if (writer != null) {
                        writer.close();
                    }
                    writer = new FileWriter(currentHistoryFile, true);

                } catch (IOException e) {
                    Tweaks.logger.warn("Could not open chat history for this world.");
                }

                Deque<ITextComponent> recent = new ArrayDeque<>();
                try (ReversedLinesFileReader reader = new ReversedLinesFileReader(currentHistoryFile, 4096, StandardCharsets.UTF_8)) {
                    String line;
                    while (recent.size() < Config.chatRestoreLimit && (line = reader.readLine()) != null) {
                        if (line.trim().isEmpty()) continue;

                        try {
                            ITextComponent component = ITextComponent.Serializer.jsonToComponent(line);
                            recent.addFirst(component);
                        } catch (JsonParseException ignored) {}
                    }
                } catch (IOException e) {
                    Tweaks.logger.warn("Could not parse chat history for this world.");
                }

                for (ITextComponent component : recent) {
                    mc.ingameGUI.getChatGUI().printChatMessage(component);
                }
            }
        }
    }
}
