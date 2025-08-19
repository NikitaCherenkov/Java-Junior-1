import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class NumberGenerator {

    private static final Random random = new Random();

    public static List<Integer> generateNumbers(int count) {
        return IntStream.range(0, count)
                .map(i -> random.nextInt(100) + 1)
                .boxed()
                .collect(Collectors.toList());
    }
}