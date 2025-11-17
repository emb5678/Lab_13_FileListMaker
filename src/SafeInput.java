import java.util.Scanner;

public class SafeInput {
    public static String getNonZeroLenLength(Scanner pipe, String prompt) {
        String retString;
        do {
            System.out.print(prompt);
            retString = pipe.nextLine();
        } while (retString.isEmpty());
        return retString;
    }

    public static int getInt(Scanner pipe, String prompt) {
        int retValue = 0;
        boolean valid = false;

        do {
            System.out.print(prompt);
            if(pipe.hasNextInt()) {
                retValue = pipe.nextInt();
                valid = true;
            } else {
                System.out.println("You did not enter a valid number.");
                pipe.nextLine();
            }
        }while(!valid);

        pipe.nextLine();
        return retValue;
    }

    public static double getDouble (Scanner pipe, String prompt) {
        double retDouble = 0;
        boolean valid = false;

        do {
            System.out.print(prompt);
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                valid = true;
            } else {
                System.out.println("You did not enter a valid double value.");
                pipe.nextLine();
            }
        }while(!valid);

        pipe.nextLine();
        return retDouble;
    }

    public static int getRangedInt (Scanner pipe, String prompt, int low, int high) {
        int rangedIntValue = 0;
        boolean valid = false;

        do {
            System.out.print(prompt + "[" + low + "," + high + "]: ");
            if (pipe.hasNextInt()) {
                rangedIntValue = pipe.nextInt();
                if (rangedIntValue >= low || rangedIntValue <= high) {
                    valid = true;
                } else {
                    System.out.println("You did not enter a valid number in range of " + low + " and " + high + ".");
                    pipe.nextLine();
                }
            } else {
                System.out.println("You did not enter a valid number.");
                pipe.nextLine();
            }
            pipe.nextLine();
        }while(!valid);

        pipe.nextLine();
        return rangedIntValue;
    }

    public static double getRangedDouble (Scanner pipe, String prompt, double low, double high) {
        double rangedDoubleValue = 0;
        boolean valid = false;

        do {
            System.out.print(prompt + "[" + low + "," + high + "]: ");
            if (pipe.hasNextDouble()) {
                rangedDoubleValue = pipe.nextDouble();
                if (rangedDoubleValue >= low || rangedDoubleValue <= high) {
                    valid = true;
                } else {
                    System.out.println("You did not enter a valid double value in the range of  " + low + " and " + high + ".");
                    pipe.nextLine();
                }
            } else {
                System.out.println("You did not enter a valid number.");
                pipe.nextLine();
            }
        }while(!valid);

        pipe.nextLine();
        return rangedDoubleValue;
    }

    public static boolean getYNConfirm (Scanner pipe, String prompt) {
        boolean ynConfirm = false;
        boolean valid = false;

        do{
            System.out.print(prompt);
            String response =  pipe.nextLine().trim();
                if (response.equalsIgnoreCase("Y")) {
                    ynConfirm = true;
                    valid = true;
                } else if (response.equalsIgnoreCase("N")) {
                    valid = true;
                } else {
                    System.out.println("You did not provide a correct letter.");
                    pipe.nextLine();
                }
        }while(!valid);

        pipe.nextLine();
        return ynConfirm;
    }

    public static String getRegExString (Scanner pipe, String prompt, String regEx) {
        String input;
        boolean valid = false;

        do {
            System.out.print(prompt + ":");
            input = pipe.nextLine();
            if (input.matches(regEx)) {
                valid = true;
            } else {
                System.out.println("You did not provide a correct regular expression.");
                pipe.nextLine();
            }
        }while(!valid);

        pipe.nextLine();
        return input;
    }

    public static void prettyHeader(String msg) {
        int width = 60;
        int msgLength = msg.length();
        int padding = (width - 6 -  msgLength) / 2;

        for (int i = 0; i <= width; i++) {
            System.out.print("*");
        }
        System.out.println();

        System.out.print("***");
        for (int i = 0; i < padding; i++) {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i <= (width - 6 - msgLength); i++) {
            System.out.print(" ");
        }
        System.out.println("***");
        for (int i = 0; i < width; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    public static double CtoF (double Celsius){
        return (Celsius * 9.0 / 5.0) + 32.0;
    }
}