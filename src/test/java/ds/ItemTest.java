package ds;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@org.junit.jupiter.api.extension.ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
public class ItemTest {

// Generated Method block from isolation: Item_compareItem_Item__TempTest.java
@Test
    public void GivenTwoItemsWithEqualValues_WhenCompareItem_ThenReturnZero() {
        // Arrange
        Item item1 = new Item();
        item1.setValue(100);
        
        Item item2 = new Item();
        item2.setValue(100);

        // Act
        int result = item1.compareItem(item2);

        // Assert
        assertEquals(0, result);
    }

    @Test
    public void GivenTwoItemsWithDifferentValues_WhenCompareItem_ThenReturnNegativeOne() {
        // Arrange
        Item item1 = new Item();
        item1.setValue(50);
        
        Item item2 = new Item();
        item2.setValue(100);

        // Act
        int result = item1.compareItem(item2);

        // Assert
        assertEquals(-1, result);
    }

    @Test
    public void GivenTwoItemsWithDifferentValues_WhenCompareItem_ThenReturnOne() {
        // Arrange
        Item item1 = new Item();
        item1.setValue(150);
        
        Item item2 = new Item();
        item2.setValue(100);

        // Act
        int result = item1.compareItem(item2);

        // Assert
        assertEquals(1, result);
    }

    @Test
    public void GivenNullItem_WhenCompareItem_ThenThrowNullPointerException() {
        // Arrange
        Item item1 = new Item();
        item1.setValue(100);
        
        Item item2 = null;

        // Act & Assert
        assertThrows(NullPointerException.class, () -> {
            item1.compareItem(item2);
        });
    }
}
