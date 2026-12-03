package ArrayProblems;

import java.util.Scanner;

public class AverageAboveTemperature {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("How many day's temperature?");
        int days = scanner.nextInt();

        int[] temps = new int[days];
        int sum = 0;

        for(int index = 0; index < days; index++) {
            System.out.println("Day " + (index + 1) + " temperature?");
            int temp = scanner.nextInt();
            temps[index] = temp;

            sum += temp;
        }

        double average = (double) sum / days;
        System.out.println("Average temperature " + average);
        int aboveAverageDays = 0;

        for (int index = 0; index < temps.length; index++){
            if(temps[index] > average) aboveAverageDays++;
        }

        System.out.println(aboveAverageDays + " days above average temperatue");
    }
}
