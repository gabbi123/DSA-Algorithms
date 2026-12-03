package ArrayProblems;

import java.util.Scanner;

public class AverageTemperature {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("How many day's temperature?");
        int days = scanner.nextInt();
        int sum = 0;

        for(int index = 1; index <= days; index++){
            System.out.print("Day " + index + " temperature?");
            sum += scanner.nextInt();
        }

        double avg = (double) sum / days;
        System.out.println("Average temperature " + avg);
    }
}
