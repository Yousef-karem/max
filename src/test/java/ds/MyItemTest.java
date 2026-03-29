package ds;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@org.junit.jupiter.api.extension.ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
public class MyItemTest {

// Generated Method block from isolation: MyItem_compareItem_Item__TempTest.java
@Test
    public void GivenTwoItemsWithEqualKeys_WhenCompareItem_ThenReturnZero() {
        // Arrange
        MyItem item1 = new MyItem(5);
        MyItem item2 = new MyItem(5);

        // Act
        int result = item1.compareItem(item2);

        // Assert
        assertEquals(0, result);
    }

    @Test
    public void GivenTwoItemsWithDifferentKeysWhereFirstIsSmaller_WhenCompareItem_ThenReturnNegativeOne() {
        // Arrange
        MyItem item1 = new MyItem(3);
        MyItem item2 = new MyItem(7);

        // Act
        int result = item1.compareItem(item2);

        // Assert
        assertEquals(-1, result);
    }

    @Test
    public void GivenTwoItemsWithDifferentKeysWhereFirstIsLarger_WhenCompareItem_ThenReturnPositiveOne() {
        // Arrange
        MyItem item1 = new MyItem(8);
        MyItem item2 = new MyItem(4);

        // Act
        int result = item1.compareItem(item2);

        // Assert
        assertEquals(1, result);
    }

    @Test
    public void GivenNullItem_WhenCompareItem_ThenThrowNullPointerException() {
        // Arrange
        MyItem item1 = new MyItem(5);
        MyItem item2 = null;

        // Act & Assert
        assertThrows(NullPointerException.class, () -> item1.compareItem(item2));
    }
}
