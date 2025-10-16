// EvenOddChecker.java

public class EvenOddChecker {
    public static void main(String[] args) {
        // Sample array of integers to check
        int[] numbers = {12, 7, 5, 18, 3, 10};

        for (int i = 0; i < numbers.length; i++) {
            int num = numbers[i];
            if (num % 2 == 0) {
                System.out.println(num + " is even");
            } else {
                System.out.println(num + " is odd");
            }
        }
    }
}

