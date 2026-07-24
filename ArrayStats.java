import java.util.Scanner;

public class ArrayStats {

    public static void main(String[] args) {
        int[] numbers;

        if (args.length > 0) {
            numbers = new int[args.length];
            for (int i = 0; i < args.length; i++) {
                try {
                    numbers[i] = Integer.parseInt(args[i]);
                } catch (NumberFormatException e) {
                    System.err.println("Invalid number: " + args[i] + " — skipping.");

                    numbers[i] = 0;
                }
            }
        } else {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter numbers separated by spaces : ");
            String line = sc.nextLine().trim();
            sc.close();

            if (line.isEmpty()) {
                System.out.println("No numbers entered. Exiting.");
                return;
            }

            String[] tokens = line.split("\\s+");
            numbers = new int[tokens.length];
            for (int i = 0; i < tokens.length; i++) {
                try {
                    numbers[i] = Integer.parseInt(tokens[i]);
                } catch (NumberFormatException e) {
                    System.err.println("Invalid number: " + tokens[i] + " — skipping (set to 0).");
                    numbers[i] = 0;
                }
            }
        }

        if (numbers.length == 0) {
            System.out.println("No valid numbers provided. Exiting.");
            return;
        }

        bubbleSort(numbers);

        int min = numbers[0];
        int max = numbers[numbers.length - 1];

        long sum = 0;          
        for (int num : numbers) {
            sum += num;
        }
        double average = (double) sum / numbers.length;

        double median;
        int n = numbers.length;
        if (n % 2 == 1) {
            median = numbers[n / 2];
        } else {
            median = (numbers[n / 2 - 1] + numbers[n / 2]) / 2.0;
        }

        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
        System.out.println("Average: " + average);
        System.out.println("Median: " + median);
    }

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
}