package com.wanda.translator;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.client.event.ClientChatEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.network.chat.Component;

@Mod.EventBusSubscriber(modid = "wanda", value = Dist.CLIENT)
public class ChatTranslator {

    @SubscribeEvent
    public static void onChatReceived(ClientChatReceivedEvent event) {
        String original = event.getMessage().getString();
        String translated = TranslatorAPI.translate(original, "tr");
        event.setMessage(Component.literal(translated));
    }

    @SubscribeEvent
    public static void onChatSend(ClientChatEvent event) {
        String original = event.getMessage();
        String translated = TranslatorAPI.translate(original, "en");
        event.setMessage(translated);
    }
}
