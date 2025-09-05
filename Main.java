import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Array Assignments Menu ===");
            for (int i = 1; i <= 27; i++) {
                System.out.println(i + ") Assignment " + i);
            }
            System.out.println("0) Exit");
            System.out.print("Choose an assignment to run: ");
            int choice = sc.nextInt();

            if (choice == 0) {
                System.out.println("Exiting... Goodbye!");
                break;
            }

            switch (choice) {
                case 1 -> averageValue();
                case 2 -> containsValue();
                case 3 -> findIndex();
                case 4 -> removeElement();
                case 5 -> maxMin();
                case 6 -> reverseArray();
                case 7 -> duplicateIntegers();
                case 8 -> duplicateStrings();
                case 9 -> commonElements();
                case 10 -> removeDuplicates();
                case 11 -> secondLargest();
                case 12 -> secondSmallest();
                case 13 -> separateEvenOdd();
                case 14 -> kLargest();
                case 15 -> kSmallest();
                case 16 -> swapTwoArrays();
                case 17 -> swapThreeNumbers();
                case 18 -> copyArray();
                case 19 -> frequencyOfElements();
                case 20 -> printReverse();
                case 21 -> printEvenPositions();
                case 22 -> printOddPositions();
                case 23 -> sumOfArray();
                case 24 -> sortAscending();
                case 25 -> sortDescending();
                case 26 -> swapTwoArraysTemp();
                case 27 -> swapThreeArraysTemp();
                default -> System.out.println("Invalid choice, try again.");
            }
        }

        sc.close();
    }

    // 1) Average value
    static void averageValue() {
        int[] arr = {10, 20, 30, 40, 50};
        int sum = 0;
        for (int n : arr) sum += n;
        double avg = (double) sum / arr.length;
        System.out.println("Average value = " + avg);
    }

    // 2) Contains value
    static void containsValue() {
        int[] arr = {1, 2, 3, 4, 5};
        int value = 3;
        boolean found = false;
        for (int n : arr) if (n == value) found = true;
        System.out.println("Contains " + value + "? " + found);
    }

    // 3) Find index
    static void findIndex() {
        int[] arr = {10, 20, 30, 40};
        int value = 30, index = -1;
        for (int i = 0; i < arr.length; i++) if (arr[i] == value) index = i;
        System.out.println("Index of " + value + " = " + index);
    }

    // 4) Remove element
    static void removeElement() {
        int[] arr = {10, 20, 30, 40, 50};
        int value = 30;
        int[] newArr = Arrays.stream(arr).filter(x -> x != value).toArray();
        System.out.println("After removing " + value + ": " + Arrays.toString(newArr));
    }

    // 5) Max & Min
    static void maxMin() {
        int[] arr = {12, 5, 78, 2, 45};
        int max = Arrays.stream(arr).max().getAsInt();
        int min = Arrays.stream(arr).min().getAsInt();
        System.out.println("Max = " + max + ", Min = " + min);
    }

    // 6) Reverse array
    static void reverseArray() {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.print("Reversed: ");
        for (int i = arr.length - 1; i >= 0; i--) System.out.print(arr[i] + " ");
        System.out.println();
    }

    // 7) Duplicate integers
    static void duplicateIntegers() {
        int[] arr = {1, 2, 3, 2, 4, 5, 1};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> dup = new HashSet<>();
        for (int n : arr) if (!seen.add(n)) dup.add(n);
        System.out.println("Duplicate integers: " + dup);
    }

    // 8) Duplicate strings
    static void duplicateStrings() {
        String[] arr = {"apple", "banana", "apple", "orange", "banana"};
        Set<String> seen = new HashSet<>();
        Set<String> dup = new HashSet<>();
        for (String s : arr) if (!seen.add(s)) dup.add(s);
        System.out.println("Duplicate strings: " + dup);
    }

    // 9) Common elements
    static void commonElements() {
        String[] arr1 = {"apple", "banana", "cherry"};
        String[] arr2 = {"banana", "cherry", "date"};
        Set<String> set1 = new HashSet<>(Arrays.asList(arr1));
        set1.retainAll(Arrays.asList(arr2));
        System.out.println("Common elements: " + set1);
    }

    // 10) Remove duplicates
    static void removeDuplicates() {
        int[] arr = {1, 2, 2, 3, 4, 4, 5};
        int[] unique = Arrays.stream(arr).distinct().toArray();
        System.out.println("Without duplicates: " + Arrays.toString(unique));
    }

    // 11) Second largest
    static void secondLargest() {
        int[] arr = {10, 20, 4, 45, 99, 99};
        int[] sorted = Arrays.stream(arr).distinct().sorted().toArray();
        System.out.println("Second largest: " + sorted[sorted.length - 2]);
    }

    // 12) Second smallest
    static void secondSmallest() {
        int[] arr = {10, 20, 4, 45, 2, 2};
        int[] sorted = Arrays.stream(arr).distinct().sorted().toArray();
        System.out.println("Second smallest: " + sorted[1]);
    }

    // 13) Separate even & odd
    static void separateEvenOdd() {
        int[] arr = {1, 2, 3, 4, 5, 6};
        List<Integer> even = new ArrayList<>();
        List<Integer> odd = new ArrayList<>();
        for (int n : arr) if (n % 2 == 0) even.add(n); else odd.add(n);
        even.addAll(odd);
        System.out.println("Even first then odd: " + even);
    }

    // 14) k largest
    static void kLargest() {
        int[] arr = {10, 4, 3, 50, 23, 90};
        int k = 3;
        Arrays.sort(arr);
        System.out.println(k + " largest: " + Arrays.toString(Arrays.copyOfRange(arr, arr.length - k, arr.length)));
    }

    // 15) k smallest
    static void kSmallest() {
        int[] arr = {10, 4, 3, 50, 23, 90};
        int k = 3;
        Arrays.sort(arr);
        System.out.println(k + " smallest: " + Arrays.toString(Arrays.copyOfRange(arr, 0, k)));
    }

    // 16) Swap two arrays
    static void swapTwoArrays() {
        int[] a = {1, 2, 3}, b = {4, 5, 6};
        int[] temp = a;
        a = b;
        b = temp;
        System.out.println("Array a: " + Arrays.toString(a));
        System.out.println("Array b: " + Arrays.toString(b));
    }

    // 17) Swap three numbers
    static void swapThreeNumbers() {
        int a = 1, b = 2, c = 3, temp;
        temp = a; a = b; b = c; c = temp;
        System.out.println("After swap: a=" + a + " b=" + b + " c=" + c);
    }

    // 18) Copy array
    static void copyArray() {
        int[] arr = {1, 2, 3, 4};
        int[] copy = Arrays.copyOf(arr, arr.length);
        System.out.println("Copied array: " + Arrays.toString(copy));
    }

    // 19) Frequency of elements
    static void frequencyOfElements() {
        int[] arr = {1, 2, 2, 3, 3, 3, 4};
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : arr) freq.put(n, freq.getOrDefault(n, 0) + 1);
        System.out.println("Frequencies: " + freq);
    }

    // 20) Print reverse
    static void printReverse() {
        int[] arr = {1, 2, 3, 4};
        for (int i = arr.length - 1; i >= 0; i--) System.out.print(arr[i] + " ");
        System.out.println();
    }

    // 21) Elements at even positions
    static void printEvenPositions() {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.print("Even positions: ");
        for (int i = 1; i < arr.length; i += 2) System.out.print(arr[i] + " ");
        System.out.println();
    }

    // 22) Elements at odd positions
    static void printOddPositions() {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.print("Odd positions: ");
        for (int i = 0; i < arr.length; i += 2) System.out.print(arr[i] + " ");
        System.out.println();
    }

    // 23) Sum of array
    static void sumOfArray() {
        int[] arr = {1, 2, 3, 4, 5};
        int sum = Arrays.stream(arr).sum();
        System.out.println("Sum = " + sum);
    }

    // 24) Sort ascending
    static void sortAscending() {
        int[] arr = {5, 2, 8, 1, 3};
        Arrays.sort(arr);
        System.out.println("Ascending: " + Arrays.toString(arr));
    }

    // 25) Sort descending
    static void sortDescending() {
        Integer[] arr = {5, 2, 8, 1, 3};
        Arrays.sort(arr, Collections.reverseOrder());
        System.out.println("Descending: " + Arrays.toString(arr));
    }

 // 26) Swap two arrays with temp
    static void swapTwoArraysTemp() {
        int[] a = {1, 2}, b = {3, 4};
        int temp;

        // swap first element
        temp = a[0]; 
        a[0] = b[0]; 
        b[0] = temp;

        // swap second element
        temp = a[1]; 
        a[1] = b[1]; 
        b[1] = temp;

        System.out.println("Array a: " + Arrays.toString(a));
        System.out.println("Array b: " + Arrays.toString(b));
    }

    // 27) Swap three arrays with temp
    static void swapThreeArraysTemp() {
        int[] a = {1}, b = {2}, c = {3};
        int temp;

        temp = a[0]; 
        a[0] = b[0]; 
        b[0] = c[0]; 
        c[0] = temp;

        System.out.println("a=" + Arrays.toString(a));
        System.out.println("b=" + Arrays.toString(b));
        System.out.println("c=" + Arrays.toString(c));
    }
}

