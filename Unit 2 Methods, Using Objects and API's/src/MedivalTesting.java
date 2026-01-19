public class MedivalTesting {

    /*
     * The top half of the knight NEVER changes.
     * Only the legs (bottom 4–5 lines) are animated to simulate a walking motion.
     */

    private static final String[] TOP_HALF = {
            "             ______ ",
            "            ( ---_ \\ ",
            "    _     __/ /__ \\_\\",
            "   / \\   | _____ |  V",
            "   |||   |{_|_|_}|",
            "   |||   |       |",
            "   |||    \\_____/ ",
            "   |||   _/ \\ /  \\_",
            "   |||  /    ==    \\",
            "___| |_/_ /  ||   __|_____",
            "\\_ _ __/| ===||===|      |",
            "  (____/|    ||   | _||_ |",
            "   | |  |    ==   |  ||  |",
            "   \\_/  \\__________\\    /",
            "         |         |\\__/"
    };

    // ---- LEG FRAMES ----
    private static final String[] LEGS_1 = {
            "        |__  | __  |",
            "       (_____|(____|"
    }; // standing neutral

    private static final String[] LEGS_2 = {
            "         |__ |__  | ",
            "        (____(____| "
    }; // left leg lifts slightly

    private static final String[] LEGS_3 = {
            "          |_|__  |  ",
            "         (__(____|  "
    }; // left leg lifts slightly

    private static final String[] LEGS_4 = {
            "           |__  |   ",
            "          ((____|   "
    }; // left leg lifts slightly

    private static final String[] LEGS_5 = {
            "           |__ | |  ",
            "          (____|_|  "
    }; // left leg lifts slightly

    private static final String[] LEGS_6 = {
            "          |__ |  |  ",
            "         (____|__|  "
    }; // left leg lifts slightly

    private static final String[] LEGS_7 = {
            "         |__ |   |  ",
            "        (____|___|  "
    }; // left leg lifts slightly

    private static final String[] LEGS_8 = {
            "         |__ | _  | ",
            "        (____|(___| "
    }; // left leg lifts slightly

        private static final String[] LEGS_9 = {
            "         |__ | __  |",
            "        (____|(____|"
    }; // left leg lifts slightly

        private static final String[] LEGS_10 = {
            "         |__ | _  | ",
            "        (____|(___| "
    }; // left leg lifts slightly

        private static final String[] LEGS_11 = {
            "         |__ |   |  ",
            "        (____|___|  "
    }; // left leg lifts slightly

        private static final String[] LEGS_12 = {
            "          |__ |  |  ",
            "         (____|__|  "
    }; // left leg lifts slightly

        private static final String[] LEGS_13 = {
            "           |__ | |  ",
            "          (____|_|  "
    }; // left leg lifts slightly

        private static final String[] LEGS_14 = {
            "           |__  |   ",
            "          ((____|   "
    }; // left leg lifts slightly

        private static final String[] LEGS_15 = {
            "          |_|__  |  ",
            "         (__(____|  "
    }; // left leg lifts slightly

        private static final String[] LEGS_16 = {
            "         |__ |__  | ",
            "        (____(____| "
    }; // left leg lifts slightly

        private static final String[] LEGS_17 = {
            "        |__  | __  |",
            "       (_____|(____|"
    }; // standing neutral

    // Combine top and bottom for each frame
    private static final String[][] FRAMES = {
            combine(TOP_HALF, LEGS_1),
            combine(TOP_HALF, LEGS_2),
            combine(TOP_HALF, LEGS_3),
            combine(TOP_HALF, LEGS_4),
            combine(TOP_HALF, LEGS_5),
            combine(TOP_HALF, LEGS_6),
            combine(TOP_HALF, LEGS_7),
            combine(TOP_HALF, LEGS_8),
            combine(TOP_HALF, LEGS_9),
            combine(TOP_HALF, LEGS_10),
            combine(TOP_HALF, LEGS_11),
            combine(TOP_HALF, LEGS_12),
            combine(TOP_HALF, LEGS_13),
            combine(TOP_HALF, LEGS_14),
            combine(TOP_HALF, LEGS_15),
            combine(TOP_HALF, LEGS_16),
            combine(TOP_HALF, LEGS_17)
    };

    public static void main(String[] args) throws InterruptedException {
        int frameDelay = 1; // speed in milliseconds
        boolean loop = true;

        while (loop) {
            for (String[] frame : FRAMES) {
                clearScreen();
                printFrame(frame);
                Thread.sleep(frameDelay);
            }
        }
    }

    // Combine top half and bottom half of knight into a single frame
    private static String[] combine(String[] top, String[] bottom) {
        String[] combined = new String[top.length + bottom.length];
        System.arraycopy(top, 0, combined, 0, top.length);
        System.arraycopy(bottom, 0, combined, top.length, bottom.length);
        return combined;
    }

    // Print each frame line-by-line
    private static void printFrame(String[] frame) {
        for (String line : frame) {
            System.out.println(line);
        }
    }

    // Clear the console before showing the next frame
    private static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            System.out.println("Unable to clear screen: " + e.getMessage());
        }
    }
}
