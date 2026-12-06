public class FizzBuzz {
    public static String convert(int number) {
        StringBuilder result = new StringBuilder();

        if (number % 3 == 0) {
            result.append("Fizz");
        }

        if (number % 5 == 0) {
            result.append("Buzz");
        }

        return result.length() == 0
                ? String.valueOf(number)
                : result.toString();
    }
}