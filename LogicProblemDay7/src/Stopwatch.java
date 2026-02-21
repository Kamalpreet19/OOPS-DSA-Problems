import java.util.Scanner;
public class Stopwatch {
        static long startTime;
        static long endTime;

        public static void start() {
            startTime = System.currentTimeMillis();
            System.out.println("Stopwatch Started...");
        }

        public static void stop() {
            endTime = System.currentTimeMillis();
            System.out.println("Stopwatch Stopped...");
        }

        public static void getElapsedTime() {
            long elapsedTime = endTime - startTime;
            System.out.println("Elapsed Time: " + elapsedTime + " milliseconds");
            System.out.println("Elapsed Time: " + (elapsedTime / 1000.0) + " seconds");
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.println("Press Enter to START stopwatch");
            sc.nextLine();
            start();

            System.out.println("Press Enter to STOP stopwatch");
            sc.nextLine();
            stop();

            getElapsedTime();

            sc.close();
        }
    }

