import java.util.Scanner;

public class LogFileAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter log data (type 'END' on a new line to finish):");

        int errorCount = 0;
        int warningCount = 0;
        int infoCount = 0;


        while (true) {
            String line = sc.nextLine();
            if (line.equalsIgnoreCase("END")) {
                break;
            }


            line = line.toUpperCase();

            if (line.contains("ERROR")) {
                errorCount++;
            } else if (line.contains("WARNING")) {
                warningCount++;
            } else if (line.contains("INFO")) {
                infoCount++;
            }
        }

        // Display results
        System.out.println("\nLog Summary:");
        System.out.println("ERROR messages: " + errorCount);
        System.out.println("WARNING messages: " + warningCount);
        System.out.println("INFO messages: " + infoCount);

    }
}
