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
        table.setItem(4, "remove");
        assertEquals(2, table.size());
        assertEquals("remove", table.removeItem(4));
        assertEquals(1, table.size());
        assertThrows(IllegalArgumentException.class, () ->{
            table.removeItem(4);
        });
    }

    @Test
    void testContains(){
        assertTrue(table.contains(3));
        assertFalse(table.contains(4));
        table.setItem(5, "contains");
        assertTrue(table.contains(5));
        table.removeItem(5);
        assertFalse(table.contains(5));
    }

    @Test
    void testSize(){
        assertEquals(1, table.size());
        table.setItem(5, "size");
        assertEquals(2, table.size());
        table.removeItem(5);
        assertEquals(1, table.size());
    }

    @Test
    void testEntries(){
        assertEquals(new HashNode(3, "mary", null), table.entries());
        table.setItem(5, "entries");
        assertEquals(new HashNode(3, "mary", new HashNode(5, "entries", null)), table.entries());
        table.removeItem(3);
        table.removeItem(5);
        assertEquals(null, table.entries());
    }

}
