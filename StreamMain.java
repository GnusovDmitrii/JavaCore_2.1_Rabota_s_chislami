import java.util.*;

public class StreamMain {
    public static void main(String[] args) {
        List<Integer> intList = Arrays.asList
            (1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);

        System.out.print("Результат: ");

        intList.stream()
                .filter(x -> x > 0)                    // положительные
                .filter(x -> x % 2 == 0)          // чётные
                .sorted()                            // сортировка
                .forEach(x -> System.out.print(x + " "));

        System.out.println(); // Результат: 2 4 8 16 32
    }
}
