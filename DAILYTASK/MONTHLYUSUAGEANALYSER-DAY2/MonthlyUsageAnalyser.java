public class MonthlyUsageAnalyser {

    // Slab constants (sample values)
    static final int SLAB_1 = 100;
    static final int SLAB_2 = 200;
    static final int SLAB_3 = 300;

    public static void main(String[] args) {

        // 3 houses, each having usage for 12 months
        int[][] usage = {
            {80, 90, 100, 110, 120, 130, 140, 150, 160, 170, 180, 190},
            {100, 110, 120, 130, 140, 150, 160, 170, 180, 190, 200, 210},
            {50, 60, 70, 80, 90, 100, 110, 120, 130, 140, 150, 160}
        };

        for (int house = 0; house < 3; house++) {

            // long prevents integer overflow in total
            long total = 0;

            int max = usage[house][0];
            int min = usage[house][0];

            for (int month = 0; month < 12; month++) {

                total += usage[house][month];

                if (usage[house][month] > max) {
                    max = usage[house][month];
                }

                if (usage[house][month] < min) {
                    min = usage[house][month];
                }
            }

            // Explicit type casting
            double average = (double) total / 12;

            // Slab classification
            String slab = average <= SLAB_1 ? "Slab 1"
                        : average <= SLAB_2 ? "Slab 2"
                        : average <= SLAB_3 ? "Slab 3"
                        : "Slab 4";

            // Grade using ternary operator
            char grade = average <= SLAB_1 ? 'A'
                       : average <= SLAB_2 ? 'B'
                       : average <= SLAB_3 ? 'C'
                       : 'D';

            System.out.println("\nHouse " + (house + 1));
            System.out.println("Total Usage: " + total);
            System.out.println("Average Usage: " + average);
            System.out.println("Maximum Usage: " + max);
            System.out.println("Minimum Usage: " + min);
            System.out.println("Slab: " + slab);
            System.out.println("Grade: " + grade);
        }
    }
}