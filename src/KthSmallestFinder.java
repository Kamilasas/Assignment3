import java.util.Scanner;

public class KthSmallestFinder {

    // Ручная быстрая сортировка целочисленного массива (QuickSort)
    public static void sortIntegerArray(int[] numbers, int leftIndex, int rightIndex) {
        if (leftIndex >= rightIndex) {
            return;
        }

        int pivotValue = numbers[rightIndex];
        int partitionIndex = leftIndex;

        for (int currentIndex = leftIndex; currentIndex < rightIndex; currentIndex++) {
            if (numbers[currentIndex] <= pivotValue) {
                int temporaryNumber = numbers[currentIndex];
                numbers[currentIndex] = numbers[partitionIndex];
                numbers[partitionIndex] = temporaryNumber;
                partitionIndex++;
            }
        }

        numbers[rightIndex] = numbers[partitionIndex];
        numbers[partitionIndex] = pivotValue;

        sortIntegerArray(numbers, leftIndex, partitionIndex - 1);
        sortIntegerArray(numbers, partitionIndex + 1, rightIndex);
    }

    // Метод находит k-й наименьший элемент в массиве
    public static int findKthSmallestElement(int[] numbers, int targetRank) {
        sortIntegerArray(numbers, 0, numbers.length - 1);
        // Так как индексация начинается с 0, k-й элемент лежит по индексу targetRank - 1
        return numbers[targetRank - 1];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int arraySize = scanner.nextInt();
            int[] numberArray = new int[arraySize];

            for (int index = 0; index < arraySize; index++) {
                numberArray[index] = scanner.nextInt();
            }

            int targetRank = scanner.nextInt();

            int result = findKthSmallestElement(numberArray, targetRank);
            System.out.println(result);
        }

        scanner.close();
    }
}
