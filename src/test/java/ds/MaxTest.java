package ds;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@org.junit.jupiter.api.extension.ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
public class MaxTest {

// Generated Method block from isolation: Max_max_Item___int__TempTest.java
@Test
    public void GivenEmptyArray_WhenMaxCalled_ThenReturnNull() {
        Item[] items = {};
        int n = 0;
        assertNull(Max.max(items, n));
    }

    @Test
    public void GivenSingleItemArray_WhenMaxCalled_ThenReturnThatItem() {
        Item item = new Item(1);
        Item[] items = {item};
        int n = 1;
        assertEquals(item, Max.max(items, n));
    }

    @Test
    public void GivenMultipleItemsArray_WhenMaxCalled_ThenReturnTheLargestItem() {
        Item item1 = new Item(3);
        Item item2 = new Item(5);
        Item item3 = new Item(1);
        Item[] items = {item1, item2, item3};
        int n = 3;
        assertEquals(item2, Max.max(items, n));
    }

    @Test
    public void GivenItemsWithEqualValuesArray_WhenMaxCalled_ThenReturnTheFirstItem() {
        Item item1 = new Item(5);
        Item item2 = new Item(5);
        Item[] items = {item1, item2};
        int n = 2;
        assertEquals(item1, Max.max(items, n));
    }

    @Test
    public void GivenItemsWithNegativeValuesArray_WhenMaxCalled_ThenReturnTheLargestItem() {
        Item item1 = new Item(-3);
        Item item2 = new Item(-5);
        Item item3 = new Item(-1);
        Item[] items = {item1, item2, item3};
        int n = 3;
        assertEquals(item1, Max.max(items, n));
    }
}
