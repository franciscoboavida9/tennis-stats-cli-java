package francisco.tenniscli;

import francisco.tenniscli.model.Match;
import francisco.tenniscli.model.Player;
import francisco.tenniscli.model.PlayerProfile;
import francisco.tenniscli.service.StatsService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * The main entry point for the ATP Tennis CLI application.
 * Acts as the Presentation Layer, handling user input, routing requests,
 * and formatting the output to the console.
 */
public class Main {
    public static final String RANKINGS = "1";
    public static final String PROFILE = "2";
    public static final String H2H = "3";
    public static final String EXIT = "4";

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        StatsService service = new StatsService();
        String command;

        do {
            printMenu();
            command = scanner.nextLine().trim();

            switch (command) {
                case RANKINGS -> rankings(service);
                case PROFILE -> profile(service);
                case H2H -> searchH2H(service);
                case EXIT -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid command. Please type a number 1-4.");
            }
        } while (!command.equals(EXIT));

        scanner.close();
    }

    /**
     * Displays the main interaction menu to the user.
     */
    private static void printMenu() {
        System.out.println("\n=== ATP TENNIS STATS ===");
        System.out.println("1 - Search ATP Ranking");
        System.out.println("2 - View Player Profile");
        System.out.println("3 - Head-to-Head Search");
        System.out.println("4 - Exit");
        System.out.print("Choose an option (number): ");
    }

    /**
     * A generic helper to format and print the results from the StatsService.
     * Safely handles nulls, single objects, and Lists.
     */
    private static <T> void printResult(T result, String name) {
        if (result == null) {
            System.out.println("Could not find data for '" + name + "'.");
        } else {
            if (result instanceof List<?> listResult) {
                System.out.println("\nRecent matches:");

                // Defined table borders based on column widths (10, 15, 36)
                String border = "+------------+---------------+--------------------------------------+";
                String headerBorder = "+============+===============+======================================+";
                String headerRow = String.format("| %-10s | %-15s | %-36s |", "Date", "Winner", "Result");

                System.out.println(border);
                System.out.println(headerRow);
                System.out.println(headerBorder);

                for (Object item : listResult) {
                    System.out.println(item);
                }

                System.out.println(border);
            } else {
                System.out.println(result);
            }
        }
    }

    private static void rankings(StatsService service) {
        System.out.print("Enter player name to check ranking: ");
        String name = scanner.nextLine().trim();

        try {
            Player player = service.getPlayerRanking(name);
            printResult(player, name);
        } catch (IOException e) {
            System.out.println("Could not connect to the ATP server. Check your internet.");
        } catch (InterruptedException e) {
            System.out.println("The request was interrupted.");
        }
    }

    private static void profile(StatsService service) {
        System.out.print("Enter player name to check player profile: ");
        String name = scanner.nextLine().trim();

        try {
            PlayerProfile profile = service.getPlayerInfo(name);
            printResult(profile, name);
        } catch (IOException e) {
            System.out.println("Could not connect to the ATP server. Check your internet.");
        } catch (InterruptedException e) {
            System.out.println("The request was interrupted.");
        }
    }

    private static void searchH2H(StatsService service) {
        System.out.print("Enter Player1 name: ");
        String name1 = scanner.nextLine().trim();

        System.out.print("Enter Player2 name: ");
        String name2 = scanner.nextLine().trim();

        try {
            List<Match> matches = service.getH2H(name1, name2);

            List<Match> result;
            if (matches == null || matches.isEmpty()) {
                result = null;
            } else {
                result = matches;
            }

            String message = name1 + " vs " + name2;
            printResult(result, message);
        } catch (IOException e) {
            System.out.println("Could not connect to the ATP server. Check your internet.");
        } catch (InterruptedException e) {
            System.out.println("The request was interrupted.");
        }
    }

}