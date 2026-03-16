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

    private static final String[] JOKES = {
        "😂 Why do Java developers wear glasses? Because they don't C#.",
        "😅 I would tell you a UDP joke, but you might not get it.",
        "🤓 A SQL query walks into a bar, walks up to two tables and asks: 'Can I join you?'",
        "☕ Java is like coffee. Good until it throws exceptions.",
        "🐛 Debugging: Removing the needles from the haystack.",
        "💻 A programmer's wife tells him: 'Go to the store and buy a loaf of bread. If they have eggs, buy a dozen.' He returns with 12 loaves.",
        "🧠 There are only 10 types of people in the world: those who understand binary and those who don't.",
        "🚀 Why did the developer go broke? Because he used up all his cache.",
        "😎 I changed my password to 'incorrect'. So whenever I forget it, the computer tells me 'Your password is incorrect.'",
        "📦 Why did the JavaScript developer leave? Because he didn't know how to 'this'.",
        "🔥 A good programmer is someone who always looks both ways before crossing a one-way street.",
        "📊 Hardware: The part of a computer you can kick.",
        "🪲 99 little bugs in the code, 99 bugs in the code. Take one down, patch it around… 127 bugs in the code.",
        "📡 Why did the computer show up at work late? It had a hard drive.",
        "🔁 Programmer: 'It works on my machine.'",
        "💡 Real programmers count from 0.",
        "🧱 Why do programmers prefer dark mode? Because light attracts bugs.",
        "🧩 Software developers like to solve problems. If there are no problems, they create them.",
        "📱 I just got fired from the keyboard factory. They said I wasn't putting in enough shifts.",
        "🧑‍💻 Programming is 10% writing code and 90% understanding why it doesn't work.",
        "📉 The code that works today will fail tomorrow… just wait.",
        "🤖 AI won't replace programmers… but it will write better error messages.",
        "🪄 Java: Write once, debug everywhere.",
        "🔒 I told my computer I needed a break… now it won't stop sending me KitKat ads.",
        "🧑‍🚀 Why did the programmer quit his job? Because he didn't get arrays.",
        "📂 Git commit message: 'fix stuff'",
        "😵 Stack Overflow: Where programmers go when Google fails.",
        "💥 First rule of programming: If it works, don't touch it.",
        "📈 Programmer productivity rule: Coffee in → Code out.",
        "🧊 My code doesn't have bugs… it develops random features."

    };

    private String getRandomJoke() {
        return JOKES[random.nextInt(JOKES.length)];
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
