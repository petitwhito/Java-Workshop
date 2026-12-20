package fr.epita.assistants.linkedlist;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.*;

public class LinkedListTests {
    @Test
    @Timeout(value = 10, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    public void testInsertOne() {
        LinkedList<Integer> list = new LinkedList<>();
        list.insert(12);
        assertEquals(Integer.valueOf(12), list.get(0), "Invalid element");
    }

    @Test
    @Timeout(value = 10, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    public void testGetFail() {
        LinkedList<Integer> list = new LinkedList<>();
        list.insert(3);
        list.insert(5);
        list.insert(2);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(4));
    }

    @Test
    @Timeout(value = 10, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    public void testRemoveNotPresent() {
        LinkedList<Integer> list = new LinkedList<>();
        list.insert(1);
        list.insert(2);
        list.insert(3);
        list.insert(4);
        assertNull(list.remove(12), "Invalid return value of remove()");
    }

    @Test
    @Timeout(value = 10, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    public void testInsertNullAtEnd() {
        LinkedList<Integer> list = new LinkedList<>();
        list.insert(3);
        list.insert(1);
        list.insert(null);
        assertEquals(3, list.size());
        assertEquals(Integer.valueOf(1), list.get(0));
        assertEquals(Integer.valueOf(3), list.get(1));
        assertNull(list.get(2), "null elements should be at the end of the list");
    }

    @Test
    @Timeout(value = 10, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    public void testInsertNullFirstThenValue() {
        LinkedList<Integer> list = new LinkedList<>();
        list.insert(null);
        list.insert(5);
        assertEquals(2, list.size());
        assertEquals(Integer.valueOf(5), list.get(0));
        assertNull(list.get(1), "null elements should be at the end of the list");
    }

    @Test
    @Timeout(value = 10, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    public void testInsertSeveralNullsStaySorted() {
        LinkedList<Integer> list = new LinkedList<>();
        list.insert(null);
        list.insert(2);
        list.insert(null);
        list.insert(1);
        assertEquals(4, list.size());
        assertEquals(Integer.valueOf(1), list.get(0));
        assertEquals(Integer.valueOf(2), list.get(1));
        assertNull(list.get(2));
        assertNull(list.get(3));
    }

    @Test
    @Timeout(value = 10, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    public void testRemoveNull() {
        LinkedList<Integer> list = new LinkedList<>();
        list.insert(1);
        list.insert(null);
        list.insert(2);
        // Removing null returns null, like removing an absent element:
        // the size is what proves the element was actually removed.
        assertNull(list.remove(null));
        assertEquals(2, list.size());
        assertEquals(Integer.valueOf(1), list.get(0));
        assertEquals(Integer.valueOf(2), list.get(1));
    }

    @Test
    @Timeout(value = 10, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    public void testRemoveNullAbsent() {
        LinkedList<Integer> list = new LinkedList<>();
        list.insert(1);
        assertNull(list.remove(null));
        assertEquals(1, list.size());
        assertEquals(Integer.valueOf(1), list.get(0));
    }
    // add your own tests here
}
