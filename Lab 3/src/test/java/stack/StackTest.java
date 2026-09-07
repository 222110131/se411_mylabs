package stack;

import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class StackTest {

    @Test
    void popReturnsMostRecentlyPushedElement() {
        Stack stringStack = new Stack();
        stringStack.push("Z");
        stringStack.push("A");
        assertEquals("A", stringStack.pop());
    }

    @Test
    void popOnEmptyStackThrowsNoSuchElementException() {
        Stack stringStack = new Stack();
        NoSuchElementException thrown = assertThrows(
            NoSuchElementException.class,
            () -> stringStack.pop()
        );
        assertEquals("Stack is empty,can’t pop", thrown.getMessage());
    }

    @Test
    void multiplePopsReturnElementsInLifoOrder() {
        Stack stringStack = new Stack();
        stringStack.push("A");
        stringStack.push("B");
        stringStack.push("C");
        assertEquals("C", stringStack.pop());
        assertEquals("B", stringStack.pop());
        assertEquals("A", stringStack.pop());
    }

    @Test
    void newStackIsEmpty() {
        Stack stringStack = new Stack();
        assertTrue(stringStack.isEmpty());
    }

    @Test
    void sizeIncreasesWithPushAndDecreasesWithPop() {
        Stack stringStack = new Stack();
        assertEquals(0, stringStack.size());
        stringStack.push("A");
        assertEquals(1, stringStack.size());
        stringStack.push("B");
        assertEquals(2, stringStack.size());
        stringStack.pop();
        assertEquals(1, stringStack.size());
        stringStack.pop();
        assertEquals(0, stringStack.size());
    }

    @Test
    void pushRejectsNull() {
        Stack stringStack = new Stack();
        assertThrows(IllegalArgumentException.class, () -> stringStack.push(null));
    }

    @Test
    void singleElementPopEmptiesStack() {
        Stack stringStack = new Stack();
        stringStack.push("only");
        assertEquals("only", stringStack.pop());
        assertTrue(stringStack.isEmpty());
    }
}
