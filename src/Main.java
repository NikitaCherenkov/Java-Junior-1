import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = NumberGenerator.generateNumbers(20);
        System.out.println("Список чисел: " + numbers);
        NumberService numberService = new NumberService();
        double average = numberService.calculateEvenNumbersAverage(numbers);
        System.out.println("Среднее значение четных чисел: " + average);

        List<Integer> fixedNumbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("\nСписок: " + fixedNumbers);
        System.out.println("Среднее значение четных чисел: " +
                numberService.calculateEvenNumbersAverage(fixedNumbers));
    }
}