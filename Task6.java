// task1
public class Temperature {
    static double hesabla(double derece) {
        return derece * 9 / 5 + 32;
    }

    public static void main(String[] args) {
        for (int i = -20; i <= 40; i += 5) {
            double netice = hesabla(i);
            System.out.printf("%d %.1f%n", i, netice);
        }
    }
}

//task2


import java.util.Scanner;

public class Password {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Password: ");
        String password = input.nextLine();

        boolean length = password.length() >= 8;
        boolean upper = false, lower = false;
        boolean digit = false, symbol = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) upper = true;
            if (Character.isLowerCase(ch)) lower = true;
            if (Character.isDigit(ch)) digit = true;
            if (!Character.isLetterOrDigit(ch)) symbol = true;
        }

        int score = 0;
        if (length) score++;
        if (upper) score++;
        if (lower) score++;
        if (digit) score++;
        if (symbol) score++;

        String strength = score <= 2 ? "Weak" :
                          score <= 4 ? "Medium" : "Strong";

        System.out.println("Score: " + score + "/5 -> " + strength);
        System.out.print("Missing: ");

        boolean missing = false;

        if (!length) {
            System.out.print("at least 8 characters");
            missing = true;
        }
        if (!upper) {
            if (missing) System.out.print(", ");
            System.out.print("uppercase letter");
            missing = true;
        }
        if (!lower) {
            if (missing) System.out.print(", ");
            System.out.print("lowercase letter");
            missing = true;
        }
        if (!digit) {
            if (missing) System.out.print(", ");
            System.out.print("digit");
            missing = true;
        }
        if (!symbol) {
            if (missing) System.out.print(", ");
            System.out.print("symbol");
            missing = true;
        }

        if (!missing) System.out.print("none");

        input.close();
    }
}
 //task3 

import java.util.Random;
import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int secret = random.nextInt(50) + 1;
        int tries = 0;
        boolean won = false;

        while (tries < 6 && !won) {
            System.out.print("Guess (1-50): ");

            if (!input.hasNextInt()) {
                System.out.println("Enter a number");
                input.next();
                continue;
            }

            int guess = input.nextInt();

            if (guess < 1 || guess > 50) {
                System.out.println("Enter a number from 1 to 50");
                continue;
            }

            tries++;

            if (guess == secret) {
                System.out.println("Correct");
                System.out.println("Tries used: " + tries);
                won = true;
            } else if (guess < secret) {
                System.out.println("Higher");
            } else {
                System.out.println("Lower");
            }

            if (!won && tries < 6) {
                System.out.println((6 - tries) + " tries left");
            }
        }

        if (!won) {
            System.out.println("You lost number was: " + secret);
        }

        input.close();
    }
}
//task4 

public class Shopping {
    public static void main(String[] args) {

        String[] products = {"Notebook", "Backpack", "Book", "Folder"};
        double[] prices = {3.50, 45.00, 10.50, 7.00};
        int[] amounts = {4, 1, 3, 5};

        double subtotal = 0;

        System.out.printf("%-15s %10s %5s %10s%n",
                "Product", "Price", "Quantity", "Total");

        for (int i = 0; i < products.length; i++) {
            double total = prices[i] * amounts[i];
            subtotal = subtotal + total;

            System.out.printf("%-15s %10.2f %5d %10.2f%n",
                    products[i], prices[i], amounts[i], total);
        }

        double discount = 0;

        if (subtotal > 100) {
            discount = subtotal * 10 / 100;
        }

        double finalTotal = subtotal - discount;

        System.out.printf("%-30s %10.2f%n", "Subtotal:", subtotal);
        System.out.printf("%-30s %10.2f%n", "Discount:", discount);
        System.out.printf("%-30s %10.2f%n", "Final total:", finalTotal);
    }
}
 
//task5

import java.util.Scanner;

public class Analyzer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Text: ");
        String text = input.nextLine();

        int sait = 0;
        int samit = 0;
        int digits = 0;
        int spaces = 0;

        String saitler = "aeiou";

        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));

            if (Character.isDigit(ch)) {
                digits++;
            } else if (ch == ' ') {
                spaces++;
            } else if (Character.isLetter(ch)) {
                if (saitler.indexOf(ch) >= 0) {
                    sait++;
                } else {
                    samit++;
                }
            }
        }

        String trimmed = text.trim();
        String[] words;

        if (trimmed.isEmpty()) {
            words = new String[0];
        } else {
            words = trimmed.split("\\s+");
        }

        String longest = "";

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        System.out.println("Words: " + words.length);
        System.out.println("Sait: " + sait);
        System.out.println("Samit: " + samit);
        System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces);

        if (longest.isEmpty()) {
            System.out.println("Longest word: (none)");
        } else {
            System.out.println("Longest word: " + longest);
        }

        input.close();
    }
}
//task6

import java.util.Scanner;

public class Factorizer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Number: ");
        int n = input.nextInt();

        if (n < 2) {
            System.out.println("Enter a number >= 2");
        } else {
            int divisor = 2;

            while (n > 1) {
                if (n % divisor == 0) {
                    System.out.print(divisor);
                    n /= divisor;

                    if (n > 1) {
                        System.out.print(" x ");
                    }
                } else {
                    divisor++;
                }
            }
        }

        input.close();
    }
}

//task7
public class Grade {

    public static void main(String[] args) {
        int[][] scores = {
            {80, 85, 88},
            {70, 72, 73},
            {90, 90, 90},
            {65, 64, 66}
        };

        double bestAverage = 0;
        int bestStudent = 0;

        System.out.print("Student averages: ");

        for (int i = 0; i < scores.length; i++) {
            int sum = 0;

            for (int score : scores[i]) {
                sum += score;
            }

            double average = (double) sum / scores[i].length;
            System.out.printf("%.1f ", average);

            if (average > bestAverage) {
                bestAverage = average;
                bestStudent = i;
            }
        }

        System.out.print("\nSubject averages: ");

        double lowestAverage = Double.MAX_VALUE;
        int hardestSubject = 0;

        for (int j = 0; j < scores[0].length; j++) {
            int sum = 0;

            for (int i = 0; i < scores.length; i++) {
                sum += scores[i][j];
            }

            double average = (double) sum / scores.length;
            System.out.printf("%.1f ", average);

            if (average < lowestAverage) {
                lowestAverage = average;
                hardestSubject = j;
            }
        }

        System.out.println();
        System.out.println("Best student: " + (bestStudent + 1));
        System.out.println("Hardest subject: " + (hardestSubject + 1));
    }
}

//task8
import java.util.Random;
import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        char[] moves = {'r', 'p', 's'};
        int playerWins = 0;
        int computerWins = 0;

        while (playerWins < 3 && computerWins < 3) {
            System.out.print("Your move (r/p/s): ");
            char player = input.nextLine().toLowerCase().charAt(0);

            if ("rps".indexOf(player) == -1) {
                System.out.println("Invalid move");
                continue;
            }

            char computer = moves[random.nextInt(3)];

            String[] names = {"rock", "paper", "scissors"};

            System.out.println("Computer chose "
                    + names["rps".indexOf(computer)]);

            if (player == computer) {
                System.out.println("Draw");
            } else if (
                (player == 'r' && computer == 's') ||
                (player == 'p' && computer == 'r') ||
                (player == 's' && computer == 'p')
            ) {
                playerWins++;
                System.out.println("You win this round!");
            } else {
                computerWins++;
                System.out.println("Computer wins this round!");
            }

            System.out.println("Score: "
                    + playerWins + "-" + computerWins);
        }

        if (playerWins == 3) {
            System.out.println("You win the game!");
        } else {
            System.out.println("Computer wins the game!");
        }

        input.close();
    }
}
//taskk9
import java.util.Scanner;

public class OX {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };

        char player = 'X';
        boolean gameOver = false;

        while (!gameOver) {
            for (int i = 0; i < 3; i++) {
                System.out.println(" " + board[i][0] + " | "
                        + board[i][1] + " | " + board[i][2]);

                if (i < 2) {
                    System.out.println("---+---+---");
                }
            }

            System.out.print("Player " + player
                    + ", enter row and column (1-3): ");

            int row = input.nextInt() - 1;
            int col = input.nextInt() - 1;

            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid position!");
                continue;
            }

            if (board[row][col] != ' ') {
                System.out.println("Square is taken!");
                continue;
            }

            board[row][col] = player;

            boolean win = false;

            for (int i = 0; i < 3; i++) {
                if ((board[i][0] == player
                        && board[i][1] == player
                        && board[i][2] == player)
                    || (board[0][i] == player
                        && board[1][i] == player
                        && board[2][i] == player)) {
                    win = true;
                }
            }

            if ((board[0][0] == player
                    && board[1][1] == player
                    && board[2][2] == player)
                || (board[0][2] == player
                    && board[1][1] == player
                    && board[2][0] == player)) {
                win = true;
            }

            if (win) {
                System.out.println(player + " wins!");
                gameOver = true;
            } else {
                boolean full = true;

                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        if (board[i][j] == ' ') {
                            full = false;
                        }
                    }
                }

                if (full) {
                    System.out.println("Draw!");
                    gameOver = true;
                } else {
                    player = (player == 'X') ? 'O' : 'X';
                }
            }
        }

        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | "
                    + board[i][1] + " | " + board[i][2]);

            if (i < 2) {
                System.out.println("---+---+---");
            }
        }

        input.close();
    }
}
//task10
import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String pin = "1234";
        double balance = 500;
        String[] transactions = new String[5];
        int count = 0;
        boolean login = false;

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter PIN: ");

            if (input.nextLine().equals(pin)) {
                login = true;
                break;
            }

            System.out.println("Wrong PIN!");
        }

        if (!login) {
            System.out.println("Card blocked.");
            input.close();
            return;
        }

        int choice = 0;

        while (choice != 5) {
            System.out.println("\n=== ATM ===");
            System.out.println("1. Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Mini-statement");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Enter a number!");
                input.next();
                continue;
            }

            choice = input.nextInt();

            if (choice == 1) {
                System.out.printf("Balance: %.2f%n", balance);

            } else if (choice == 2 || choice == 3) {
                System.out.print("Amount: ");

                if (!input.hasNextDouble()) {
                    System.out.println("Invalid amount.");
                    input.next();
                    continue;
                }

                double amount = input.nextDouble();

                if (amount <= 0) {
                    System.out.println("Invalid amount.");
                } else if (choice == 2) {
                    balance += amount;
                    System.out.printf("Deposited: %.2f%n", amount);

                    String message = "Deposit: +" + amount;

                    if (count < 5) {
                        transactions[count++] = message;
                    } else {
                        for (int i = 0; i < 4; i++) {
                            transactions[i] = transactions[i + 1];
                        }
                        transactions[4] = message;
                    }

                } else if (amount % 10 != 0) {
                    System.out.println("Enter a multiple of 10.");
                } else if (amount > balance) {
                    System.out.println("Insufficient balance.");
                } else {
                    balance -= amount;
                    System.out.printf("Withdrawn: %.2f%n", amount);

                    String message = "Withdrawal: -" + amount;

                    if (count < 5) {
                        transactions[count++] = message;
                    } else {
                        for (int i = 0; i < 4; i++) {
                            transactions[i] = transactions[i + 1];
                        }
                        transactions[4] = message;
                    }
                }

            } else if (choice == 4) {
                System.out.println("=== Mini-statement ===");

                if (count == 0) {
                    System.out.println("No transactions yet.");
                } else {
                    for (int i = count - 1; i >= 0; i--) {
                        System.out.println(transactions[i]);
                    }
                }

            } else if (choice == 5) {
                System.out.println("Goodbye.");

            } else {
                System.out.println("Invalid choice.");
            }
        }

        input.close();
    }
}
