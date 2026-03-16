package com.liseng.helper.bot;

import java.util.List;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.BotSession;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.AnswerCallbackQuery;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import com.liseng.helper.config.TelegramBotProperties;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class MyTelegramBot {

    private final TelegramBotProperties properties;
    private final TelegramUpdateHandler telegramUpdateHandler;

    private TelegramClient telegramClient;
    private TelegramBotsLongPollingApplication botsApplication;
    private BotSession botSession;

    public MyTelegramBot(TelegramBotProperties properties,
            TelegramUpdateHandler telegramUpdateHandler) {
        this.properties = properties;
        this.telegramUpdateHandler = telegramUpdateHandler;
    }

    @PostConstruct
    public void init() throws Exception {
        this.telegramClient = new OkHttpTelegramClient(properties.getToken());
        this.botsApplication = new TelegramBotsLongPollingApplication();
        this.botSession = botsApplication.registerBot(
                properties.getToken(),
                getUpdatesConsumer()
        );
    }

    @PreDestroy
    public void destroy() throws Exception {
        if (botSession != null) {
            botSession.close();
        }
        if (botsApplication != null) {
            botsApplication.close();
        }
    }

    private LongPollingUpdateConsumer getUpdatesConsumer() {
        return updates -> {
            for (Update update : updates) {
                handleUpdate(update);
            }
        };
    }

    private SendMessage buildWelcomeMessage(String chatId) {
        InlineKeyboardButton helpBtn = InlineKeyboardButton.builder()
                .text("📖 Help")
                .callbackData("/help")
                .build();

        InlineKeyboardButton jokeBtn = InlineKeyboardButton.builder()
                .text("😂 Joke")
                .callbackData("/joke")
                .build();

        InlineKeyboardButton diceBtn = InlineKeyboardButton.builder()
                .text("🎲 Dice")
                .callbackData("/dice")
                .build();

        InlineKeyboardButton chatIdBtn = InlineKeyboardButton.builder()
                .text("🆔 My Chat ID")
                .callbackData("/chatid")
                .build();

        InlineKeyboardRow row1 = new InlineKeyboardRow(helpBtn, jokeBtn, diceBtn);
        InlineKeyboardRow row2 = new InlineKeyboardRow(chatIdBtn);

        InlineKeyboardMarkup keyboard = InlineKeyboardMarkup.builder()
                .keyboard(List.of(row1, row2))
                .build();

        return SendMessage.builder()
                .chatId(chatId)
                .text("🎉 Welcome! Choose something fun:")
                .replyMarkup(keyboard)
                .build();
    }

    private void handleUpdate(Update update) {
        try {
            if (update.hasMessage() && update.getMessage().hasText()) {
                handleMessage(update);
                return;
            }

            if (update.hasCallbackQuery()) {
                handleCallback(update);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleMessage(Update update) throws Exception {
        String text = update.getMessage().getText();
        String chatId = update.getMessage().getChatId().toString();

        if ("/start".equalsIgnoreCase(text)) {
            SendMessage welcome = buildWelcomeMessage(chatId);
            telegramClient.execute(welcome);
            return;
        }

        String response = telegramUpdateHandler.handle(update);

        if (response == null || response.isBlank()) {
            return;
        }

        SendMessage message = SendMessage.builder()
                .chatId(chatId)
                .text(response)
                .build();

        telegramClient.execute(message);
    }

    private void handleCallback(Update update) throws Exception {

        String callbackData = update.getCallbackQuery().getData();
        String callbackQueryId = update.getCallbackQuery().getId();
        String chatId = update.getCallbackQuery().getMessage().getChatId().toString();

        telegramClient.execute(
                AnswerCallbackQuery.builder()
                        .callbackQueryId(callbackQueryId)
                        .build()
        );

        String response;

        if ("/chatid".equalsIgnoreCase(callbackData)) {
            response = "🆔 Your Chat ID:\n" + chatId;
        } else {
            response = telegramUpdateHandler.handleCallback(callbackData);
        }

        SendMessage message = SendMessage.builder()
                .chatId(chatId)
                .text(response)
                .build();

        telegramClient.execute(message);
    }
}
