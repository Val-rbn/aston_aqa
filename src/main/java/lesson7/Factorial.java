package lesson7;

public class Factorial {

    public long calculate(int number) {
        if (number < 0 || number >20) {
            throw new IllegalArgumentException(
                    "Число должно быть от 0 до 20"
            );
        }

        long result = 1;

        for (int i = 1; i <= number; i++) {
            result = result * i;
        }

        return result;
    }
}
