import java.util.ArrayList;
import java.util.List;

public class NumberBox<T extends Number> {
    private T item;
    private final List<Number> numbers = new ArrayList<>();

    public NumberBox() {
    }

    public NumberBox(T item) {
        this.item = item;
    }

    public void setItem(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }

    public void addNumber(Number number) {
        numbers.add(number);
    }

    public double calculateSum() {
        double sum = 0;
        for (Number number : numbers) {
            sum += number.doubleValue();
        }
        return sum;
    }

    public double sumOfList(List<? extends Number> numberList) {
        double sum = 0;
        for (Number number : numberList) {
            sum += number.doubleValue();
        }
        return sum;
    }
}
