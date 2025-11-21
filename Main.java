import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> intList = Arrays.asList
            (1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);

        List<Integer> positiveNumbers = new ArrayList<>();
        for (Integer num : intList) {
            if (num > 0) {
                positiveNumbers.add(num);
            }
        }

        List<Integer> evenPositive = new ArrayList<>();
        for (Integer num : positiveNumbers) {
            if (num % 2 == 0) {
                evenPositive.add(num);
            }
        }

        Collections.sort(evenPositive);

        System.out.print("Результат: ");
        for (Integer num : evenPositive) {
            System.out.print(num + " ");
        }
        System.out.println(); // Результат: 2 4 8 16 32
    }
}
