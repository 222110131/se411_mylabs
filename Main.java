import java.util.Arrays;
import java.util.List;

public class Main {
    public static void printList(List<?> list) {
        for (Object item : list) {
            System.out.println(item);
        }
    }

    public static double sumNumbers(List<? extends Number> numbers) {
        double sum = 0;
        for (Number number : numbers) {
            sum += number.doubleValue();
        }
        return sum;
    }

    public static void main(String[] args) {
        PrintableList<String> stringList = new PrintableList<>(new String[]{"Java", "Generics", "Programming"});
        stringList.printItems();

        NumberBox<Integer> integerBox = new NumberBox<>();
        integerBox.setItem(10);
        integerBox.addNumber(2);
        integerBox.addNumber(3);
        integerBox.addNumber(5);

        System.out.println("Integer item: " + integerBox.getItem());
        System.out.println("Integer sum: " + integerBox.calculateSum());

        NumberBox<Double> doubleBox = new NumberBox<>();
        doubleBox.setItem(7.5);
        doubleBox.addNumber(1.5);
        doubleBox.addNumber(2.5);
        doubleBox.addNumber(3.0);

        System.out.println("Double item: " + doubleBox.getItem());
        System.out.println("Double sum: " + doubleBox.calculateSum());

        List<Number> numbers = Arrays.asList(4, 6, 8, 10);
        System.out.println("Sum of list: " + integerBox.sumOfList(numbers));

        // Exercise 3: generic pipeline demonstration
        PipeLine<String, String> start = new PipeLine<>();
        PipeLine<String, Integer> lengthPipeline = start.addTransformer(new Transformer<String, Integer>() {
            @Override
            public Integer transform(String input) {
                return input.length();
            }
        });

        PipeLine<String, String> textPipeline = lengthPipeline.addTransformer(new Transformer<Integer, String>() {
            @Override
            public String transform(Integer input) {
                return "Length is " + input;
            }
        });

        String output = textPipeline.execute("Hello");
        System.out.println(output);

        // Exercise 4: wildcard examples
        List<Integer> integers = Arrays.asList(1, 2, 3, 4);
        List<Double> doubles = Arrays.asList(1.5, 2.5, 3.5);

        System.out.println("Printing integer list:");
        printList(integers);

        System.out.println("Printing double list:");
        printList(doubles);

        System.out.println("Sum of integer list: " + sumNumbers(integers));
        System.out.println("Sum of double list: " + sumNumbers(doubles));
    }
}
