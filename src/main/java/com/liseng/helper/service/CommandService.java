package com.liseng.helper.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.liseng.helper.model.CommandResult;

@Service
public class CommandService {

    private final Random random = new Random();

    public CommandResult handle(String text) {
        if (text == null || text.trim().isEmpty()) {
            return CommandResult.fail("😶 You sent an empty message.");
        }

        text = text.trim();

        if (!text.startsWith("/")) {
            return CommandResult.ok("👀 I only understand commands for now. Try /help");
        }

        String[] parts = text.split("\\s+", 2);
        String command = parts[0].toLowerCase();
        String args = parts.length > 1 ? parts[1].trim() : "";

        switch (command) {
            case "/start":
                return CommandResult.ok("""
                        🎉 Hey there!
                        
                        I'm your playful Telegram bot.
                        Try /help and let's have some fun.
                        """);

            case "/help":
                return CommandResult.ok("""
                        ✨ Available commands:
                        /start - wake me up
                        /help - show commands
                        /ping - test if I'm alive
                        /time - show server time
                        /echo <text> - I repeat you
                        /joke - random joke
                        /dice - roll a number
                        /mood - check my mood
                        """);

            case "/ping":
                return CommandResult.ok("🏓 Pong! Systems look good.");

            case "/time":
                return CommandResult.ok("🕒 Server time: "
                        + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));

            case "/echo":
                if (args.isEmpty()) {
                    return CommandResult.fail("📣 Usage: /echo <text>");
                }
                return CommandResult.ok("🦜 " + args);

            case "/joke":
                return CommandResult.ok(getRandomJoke());

            case "/dice":
                return CommandResult.ok("🎲 You rolled: " + (random.nextInt(6) + 1));

            case "/mood":
                return CommandResult.ok(getRandomMood());

            default:
                return CommandResult.fail("🛸 Unknown command: " + command + "\nTry /help");
        }
    }

    private String getRandomJoke() {
        String[] jokes = {
            "😂 Why do Java developers wear glasses? Because they don't C#.",
            "😅 I would tell you a UDP joke, but you might not get it.",
            "🤓 A SQL query walks into a bar, walks up to two tables and asks: 'Can I join you?'",
            "☕ Java is like coffee. Good until it throws exceptions."
        };
        return jokes[random.nextInt(jokes.length)];
    }

    private String getRandomMood() {
        String[] moods = {
            "😎 Feeling cool and compiled.",
            "🤖 Fully operational and slightly dramatic.",
            "☕ Running on virtual coffee.",
            "✨ Happy to assist, captain.",
            "🫠 A little buggy, but lovable."
        };
        return moods[random.nextInt(moods.length)];
    }
}
