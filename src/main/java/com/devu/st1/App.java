package com.devu.st1;

public class App {
    // ANSI color codes for terminal
    private static final String[] COLORS = {
        "\u001B[31m", // red
        "\u001B[32m", // green
        "\u001B[33m", // yellow
        "\u001B[34m", // blue
        "\u001B[35m", // magenta
        "\u001B[36m"  // cyan
    };
    private static final String RESET = "\u001B[0m";

    public static void main(String[] args) throws InterruptedException {
        String text = "A  S  H  W  I  N";

        for (int size = 1; size <= 10; size++) {
            // Clear screen (ANSI escape)
            System.out.print("\033[H\033[2J");
            System.out.flush();

            // Pick random color
            String color = COLORS[size % COLORS.length];

            // Print text with increasing size (ASCII art style)
            for (int i = 0; i < size; i++) {
                System.out.println();
            }

            System.out.println(color);
            for (int i = 0; i < size; i++) {
                // repeat name with spaces for scaling effect
                System.out.println(" ".repeat(size) + text.repeat(size));
            }
            System.out.println(RESET);

            Thread.sleep(300); // delay for animation
        }

        // final glowing loop
        for (int i = 0; i < 20; i++) {
            String color = COLORS[i % COLORS.length];
            System.out.print("\033[H\033[2J");
            System.out.flush();
            System.out.println(color);
            System.out.println("\n\n\n          " + text + "\n\n\n");
            System.out.println(RESET);
            Thread.sleep(150);
        }
    }
}

