import java.util.List;
import java.util.OptionalDouble;

public class NumberService {

    public double calculateEvenNumbersAverage(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0.0;
        }

        OptionalDouble average = numbers.stream()
                .filter(number -> number % 2 == 0)
                .mapToInt(Integer::intValue)
                .average();

        return average.orElse(0.0);
    }
}