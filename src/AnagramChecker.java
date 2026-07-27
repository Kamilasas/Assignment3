import java.util.Scanner;

public class AnagramChecker {

    // Ручная быстрая сортировка массива символов (QuickSort)
    public static void sortCharacterArray(char[] characters, int leftIndex, int rightIndex) {
        if (leftIndex >= rightIndex) {
            return;
        }

        char pivotValue = characters[rightIndex];
        int partitionIndex = leftIndex;

        for (int currentIndex = leftIndex; currentIndex < rightIndex; currentIndex++) {
            if (characters[currentIndex] <= pivotValue) {
                char temporaryCharacter = characters[currentIndex];
                characters[currentIndex] = characters[partitionIndex];
                characters[partitionIndex] = temporaryCharacter;
                partitionIndex++;
            }
        }

        characters[rightIndex] = characters[partitionIndex];
        characters[partitionIndex] = pivotValue;

        sortCharacterArray(characters, leftIndex, partitionIndex - 1);
        sortCharacterArray(characters, partitionIndex + 1, rightIndex);
    }

    // Метод проверяет, являются ли две строки анаграммами
    public static boolean checkIfAnagrams(String firstWord, String secondWord) {
        if (firstWord.length() != secondWord.length()) {
            return false;
        }

        char[] firstCharArray = firstWord.toCharArray();
        char[] secondCharArray = secondWord.toCharArray();

        // Сортируем оба массива символов вручную
        sortCharacterArray(firstCharArray, 0, firstCharArray.length - 1);
        sortCharacterArray(secondCharArray, 0, secondCharArray.length - 1);

        // Поэлементное сравнение отсортированных массивов
        for (int index = 0; index < firstCharArray.length; index++) {
            if (firstCharArray[index] != secondCharArray[index]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNext()) {
            String firstWord = scanner.next();
            String secondWord = scanner.next();

            if (checkIfAnagrams(firstWord, secondWord)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }

        scanner.close();
    }
}