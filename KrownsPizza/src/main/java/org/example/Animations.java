package org.example;
import java.util.Random;

public class Animations {

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    public static void delay(int milliseconds) {

        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void typeText(String text, int speed) {

        for (int i = 0; i < text.length(); i++) {

            System.out.print(text.charAt(i));
            System.out.flush();

            delay(speed);
        }

        System.out.println();
    }
    public static void startup() {

        System.out.println();

        glitchText("[ PIZZA-LICIOUS SYSTEM ]");

        delay(500);

        typeText(WHITE + "> Initializing terminal..." + RESET, 25);

        delay(300);

        typeText(GREEN + "[ OK ] Order system loaded" + RESET, 20);

        delay(300);

        typeText(GREEN + "[ OK ] Menu database loaded" + RESET, 20);

        delay(300);

        typeText(GREEN + "[ OK ] Receipt manager online" + RESET, 20);

        delay(500);

        loadingBar("ESTABLISHING CONNECTION...");

        delay(300);

        delay(700);

        typeText(GREEN + "[ ACCESS GRANTED ]" + RESET, 40);

        delay(500);

        displayLogo();

        System.out.println();
    }
    public static void glitchText(String text) {

        Random random = new Random();

        String symbols = "!@#$%^&*0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        for (int frame = 0; frame < 15; frame++) {

            StringBuilder scrambled = new StringBuilder();

            for (int i = 0; i < text.length(); i++) {

                if (text.charAt(i) == ' ') {
                    scrambled.append(" ");
                } else {
                    int index = random.nextInt(symbols.length());
                    scrambled.append(symbols.charAt(index));
                }
            }

            System.out.print("\r" + PURPLE + scrambled + RESET);
            System.out.flush();

            delay(65);
        }

        System.out.println("\r" + WHITE + text + RESET);
    }

    public static void displayLogo() {

        System.out.println(PURPLE);

        System.out.println("""
            ██████╗ ██╗███████╗███████╗ █████╗
            ██╔══██╗██║╚══███╔╝╚══███╔╝██╔══██╗
            ██████╔╝██║  ███╔╝   ███╔╝ ███████║
            ██╔═══╝ ██║ ███╔╝   ███╔╝  ██╔══██║
            ██║     ██║███████╗███████╗██║  ██║
            ╚═╝     ╚═╝╚══════╝╚══════╝╚═╝  ╚═╝
            """);

        System.out.println(WHITE + """
            ██╗     ██╗ ██████╗██╗ ██████╗ ██╗   ██╗███████╗
            ██║     ██║██╔════╝██║██╔═══██╗██║   ██║██╔════╝
            ██║     ██║██║     ██║██║   ██║██║   ██║███████╗
            ██║     ██║██║     ██║██║   ██║██║   ██║╚════██║
            ███████╗██║╚██████╗██║╚██████╔╝╚██████╔╝███████║
            ╚══════╝╚═╝ ╚═════╝╚═╝ ╚═════╝  ╚═════╝ ╚══════╝
            """);

        System.out.println(PURPLE +
                "====================================================");

        System.out.println(WHITE +
                "  PIZZA-LICIOUS // ORDER TERMINAL v1.0");

        System.out.println(CYAN +
                "  [ GOOD TASTE. BAD INFLUENCE. ]");


        System.out.println(PURPLE +
                "====================================================" + RESET);

        System.out.println();
    }

    public static void displayHeader(String title) {

        System.out.println(PURPLE +
                "\n====================================================");

        System.out.println(WHITE + "  // " + title);

        System.out.println(PURPLE +
                "====================================================" + RESET);
    }

    public static void displayOption(String number, String option) {

        System.out.println(PURPLE + "  [" + number + "] "
                + WHITE + option + RESET);
    }

    public static void displayPrompt() {

        System.out.print(CYAN + "\n  pizza@terminal:~$ " + RESET);
    }

    public static void loadingBar(String message) {

        System.out.println(CYAN + "\n  " + message + RESET);

        for (int progress = 0; progress <= 100; progress += 5) {

            int filled = progress / 5;
            int empty = 20 - filled;

            String bar = "█".repeat(filled)
                    + "░".repeat(empty);

            System.out.print("\r  " + PURPLE + "[" + bar + "] "
                    + WHITE + progress + "%" + RESET);

            System.out.flush();

            delay(60);
        }

        System.out.println(GREEN + " [ COMPLETE ]" + RESET);
    }
    public static void checkoutAnimation() {

        loadingBar("FINALIZING ORDER...");

        delay(300);

        typeText(GREEN + "[ OK ] Order confirmed" + RESET, 25);

        delay(200);

        typeText(GREEN + "[ OK ] Receipt generated" + RESET, 25);

        delay(400);

        glitchText("[ ORDER COMPLETE ]");

        System.out.println(PURPLE +
                "====================================================");

        System.out.println(WHITE +
                "           TRANSACTION SUCCESSFUL");

        System.out.println(CYAN +
                "  Hope you got a good taste of our bad influence.");

        System.out.println(WHITE +
                "       THANK YOU FOR CHOOSING US.");

        System.out.println(PURPLE +
                "====================================================" + RESET);

        delay(1000);
    }
}