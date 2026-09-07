package stack;

import java.util.NoSuchElementException;

public class Stack {
    private String[] elements;
    private int size;

    public Stack() {
        elements = new String[10];
        size = 0;
    }

    public void push(String item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot push null");
        }
        if (size == elements.length) {
            String[] newElements = new String[elements.length * 2];
            System.arraycopy(elements, 0, newElements, 0, elements.length);
            elements = newElements;
        }
        elements[size++] = item;
    }

    public String pop() {
        if (size == 0) {
            throw new NoSuchElementException("Stack is empty,can’t pop");
        }
        String item = elements[--size];
        elements[size] = null;
        return item;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
