package com.liseng.helper.bot;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

import com.liseng.helper.model.CommandResult;
import com.liseng.helper.service.CommandService;

@Component
public class TelegramUpdateHandler {

    private final CommandService commandService;

    public TelegramUpdateHandler(CommandService commandService) {
        this.commandService = commandService;
    }

    public String handle(Update update) {
        if (update == null || !update.hasMessage() || !update.getMessage().hasText()) {
            return "🤷 I can only read text messages for now.";
        }

        String text = update.getMessage().getText();

        if (text.startsWith("/")) {
            CommandResult result = commandService.handle(text);
            return result.getMessage();
        }

        return randomChatReply(text);
    }

    private String randomChatReply(String text) {
        String lower = text.toLowerCase();

        if (lower.contains("hello") || lower.contains("hi")) {
            return "👋 Hey hey!";
        }
        if (lower.contains("thank")) {
            return "😊 You're welcome!";
        }
        if (lower.contains("bye")) {
            return "👋 Bye! Don't forget me.";
        }

        return "😄 I saw: " + text + "\nTry /help for commands.";
    }

    public String handleCallback(String callbackData) {
        CommandResult result = commandService.handle(callbackData);
        return result.getMessage();
    }
}
