import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int days = input.nextInt();

        double[] temperatures = new double[days];

        for (int i = 0; i < days; i++) {
            System.out.print("Enter temperature for day " + (i + 1) + ": ");
            temperatures[i] = input.nextDouble();
        }

        double sum = 0;
        for (int i = 0; i < days; i++) {
            sum += temperatures[i];
        }
        double mean = sum / days;

        for (int i = 0; i < days - 1; i++) {
            for (int j = i + 1; j < days; j++) {
                if (temperatures[i] > temperatures[j]) {
                    double temp = temperatures[i];
                    temperatures[i] = temperatures[j];
                    temperatures[j] = temp;
                }
            }
        }

        System.out.println("\nSorted Temperatures:");
        for (int i = 0; i < days; i++) {
            System.out.print(temperatures[i] + " ");
        }
        System.out.println();

        double median;
        if (days % 2 != 0) {
            median = temperatures[days / 2];
        } else {
            median = (temperatures[(days / 2) - 1] + temperatures[days / 2]) / 2;
        }

        double range = temperatures[days - 1] - temperatures[0];

        double varianceSum = 0;
        for (int i = 0; i < days; i++) {
            varianceSum += Math.pow(temperatures[i] - mean, 2);
        }
        double variance = varianceSum / days;

        double standardDeviation = Math.sqrt(variance);

        System.out.printf("\nMean: %.2f\n", mean);
        System.out.printf("Median: %.2f\n", median);
        System.out.printf("Range: %.2f\n", range);
        System.out.printf("Variance: %.2f\n", variance);
        System.out.printf("Standard Deviation: %.2f\n\n", standardDeviation);

        if (standardDeviation < 2) {
            System.out.println("Temperatures are very consistent");
        } else if (standardDeviation < 5) {
            System.out.println("Temperatures show moderate variation");
        } else {
            System.out.println("Temperatures vary significantly");
        }

        input.close();
    }
}
