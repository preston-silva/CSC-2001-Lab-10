import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // Test Table
    HashTable<Integer, String> table = new HashTable<>(new HashNode[]{new HashNode<>(3, "mary", null)}, 1);

    @Test
    void testEmptyTable(){
        assertEquals(new HashTable(new HashNode[10], 0), HashTable.emptyHashTable());
    }

    @Test
    void testGetItem(){
        assertEquals("mary", table.getItem(3));
        assertThrows(IllegalArgumentException.class, () -> {
            table.getItem(2);
        });
    }

    @Test
    void testSetItem(){
        table.setItem(5, "five");
        assertEquals("five", table.getItem(5));
        table.setItem(3, "replaced");
        assertEquals("replaced", table.getItem(3));
        assertEquals(2, table.size());
    }

    @Test
    void testRemoveItem(){

    }

}
