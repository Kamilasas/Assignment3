import java.util.Scanner;

public class MedianFinder {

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

    // Метод находит медиану отсортированного массива
    public static int findMedianValue(int[] numbers) {
        sortIntegerArray(numbers, 0, numbers.length - 1);
        int middleIndex = numbers.length / 2;
        return numbers[middleIndex];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int arraySize = scanner.nextInt();
            int[] numberArray = new int[arraySize];

            for (int index = 0; index < arraySize; index++) {
                numberArray[index] = scanner.nextInt();
            }

            int median = findMedianValue(numberArray);
            System.out.println(median);
        }

        scanner.close();
    }
}