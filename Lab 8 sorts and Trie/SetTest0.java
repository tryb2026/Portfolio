import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


public class SetTest0 {

    @Test
    void testSet() {

        Set t = new Set();

        // test find and insert
        assertFalse(t.find("hello"));
        assertTrue(t.insert("hello"));
        assertTrue(t.find("hello"));
        assertEquals(1, t.size());

        assertFalse(t.insert("hello"));
        assertTrue(t.find("hello"));
        assertEquals(1, t.size());

        // test erase
        assertTrue(t.erase("hello"));
        assertFalse(t.find("hello"));
        assertEquals(0, t.size());

        assertFalse(t.erase("hell"));
        assertFalse(t.find("hell"));
        assertEquals(0, t.size());
    }

    @Test void testInitialSize() {
        Set t = new Set();
        assertEquals(0, t.size());
    }
    @Test void testSizeAfterInsert() {
        Set t = new Set();
        t.insert("Hello");
        System.out.println(t.insert("Hello"));
        //no hello was inserted
        assertTrue(t.insert("Hello"));
        System.out.println(t.insert("Hello"));
        assertEquals(0,t.size());
    }
    @Test  void sizeAfterInsert3() {
        Set t = new Set();
        t.insert("Hello");
        t.insert("World");
        t.insert("My name is");
        assertTrue(t.insert("Hello"));
        System.out.println("Hello = " + t.insert("Hello"));
        assertTrue(t.insert("World"));
        System.out.println("World =" + t.insert("World"));
        assertTrue(t.insert("My name is"));
        System.out.println("My name is =" + t.insert("My name is"));

    }
}
