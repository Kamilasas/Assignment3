import java.util.Scanner;

public class OptimalShippingCapacity {

    public static boolean canShipWithinDays(int[] packageWeights, int allowedDays, int truckCapacity) {
        int requiredDays = 1;
        int currentDayWeight = 0;

        for (int weight : packageWeights) {
            if (weight > truckCapacity) {
                return false;
            }

            if (currentDayWeight + weight > truckCapacity) {
                requiredDays++;
                currentDayWeight = weight;
            } else {
                currentDayWeight += weight;
            }
        }

        return requiredDays <= allowedDays;
    }

    public static int calculateMinTruckCapacity(int[] packageWeights, int allowedDays) {
        int minimumCapacityBoundary = 0;
        int maximumCapacityBoundary = 0;

        for (int weight : packageWeights) {
            if (weight > minimumCapacityBoundary) {
                minimumCapacityBoundary = weight;
            }
            maximumCapacityBoundary += weight;
        }

        int optimalCapacity = maximumCapacityBoundary;

        while (minimumCapacityBoundary <= maximumCapacityBoundary) {
            int middleCapacity = minimumCapacityBoundary + (maximumCapacityBoundary - minimumCapacityBoundary) / 2;

            if (canShipWithinDays(packageWeights, allowedDays, middleCapacity)) {
                optimalCapacity = middleCapacity;
                maximumCapacityBoundary = middleCapacity - 1;
            } else {
                minimumCapacityBoundary = middleCapacity + 1;
            }
        }

        return optimalCapacity;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int numberOfPackages = scanner.nextInt();
            int allowedDays = scanner.nextInt();

            int[] packageWeights = new int[numberOfPackages];
            for (int index = 0; index < numberOfPackages; index++) {
                packageWeights[index] = scanner.nextInt();
            }

            int minCapacity = calculateMinTruckCapacity(packageWeights, allowedDays);
            System.out.println(minCapacity);
        }

        scanner.close();
    }
}