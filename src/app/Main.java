package app;

import java.util.Arrays;

public class Main {

    public static void demonstrateAlgorithms(int size, int min, int max, int target) {
        int[] array = ArrayUtils.generateRandomArray(size, min, max);
        System.out.println("Початковий масив:   " + Arrays.toString(array));

        ArrayUtils.mergeSort(array);
        System.out.println("Відсортований масив: " + Arrays.toString(array));

        int index = ArrayUtils.binarySearch(array, target);
        if (index != -1) {
            System.out.println("Елемент " + target + " знайдено за індексом: " + index);
        } else {
            System.out.println("Елемент " + target + " у масиві не знайдено.");
        }
    }

    public static void main(String[] args) {
        int size = 12;
        int min = 1;
        int max = 50;

        int[] sampleArray = ArrayUtils.generateRandomArray(size, min, max);
        int targetValue = sampleArray[size / 2];

        System.out.println("=== Приклад 1: пошук існуючого елемента (" + targetValue + ") ===");
        System.out.println("Початковий масив:   " + Arrays.toString(sampleArray));
        ArrayUtils.mergeSort(sampleArray);
        System.out.println("Відсортований масив: " + Arrays.toString(sampleArray));

        int foundIndex = ArrayUtils.binarySearch(sampleArray, targetValue);
        System.out.println("Результат пошуку " + targetValue + ": індекс = " + foundIndex);

        System.out.println("\n=== Приклад 2: демонстрація роботи на новому масиві ===");
        demonstrateAlgorithms(10, 0, 100, 42);
    }
}