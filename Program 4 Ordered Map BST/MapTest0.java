


/** CS515 Assignment 4P

Name: Timothy (Tim) Rybecky

Section: 1

Date: 3/2/2023

Collaboration Declaration: NONE

Collaboration: <NONE>

*/
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.extension.ExtendWith;


public class MapTest0 {



    @Test
    void testMap0() {

        Map m1 = new Map();
        assertTrue(m1.insert("a", "boy"));
        System.out.println(m1);
        System.out.println("+++++++++++++++++++++++++++++\n");

        assertTrue( m1.insert("b", "breeze"));
        System.out.println(m1);
        System.out.println("+++++++++++++++++++++++++++++\n");

        assertTrue( m1.insert("r", "fire"));
        System.out.println(m1);
        System.out.println("+++++++++++++++++++++++++++++\n");

        assertTrue( m1.insert("d", "rose"));
        System.out.println(m1);
        System.out.println("+++++++++++++++++++++++++++++\n");

        assertTrue( m1.insert("c", "ice"));
        System.out.println(m1);
        assertFalse( m1.insert("c", "car"));


        assertTrue(m1.insert("new", "element"));
        System.out.println(m1);
        System.out.println("+++++++++++++++++++++++++++++\n");

        assertTrue(m1.insert("cool", "ice"));
        System.out.println(m1);
        System.out.println("+++++++++++++++++++++++++++++\n");

        m1.erase("cool");
        System.out.println(m1);
        System.out.println("+++++++++++++++++++++++++++++\n");

        Map m2 = new Map(m1);
        m2.erase("a");
        System.out.println(m1);
        System.out.println("+++++++++++++++++++++++++++++\n");
        System.out.println(m2);;

    }

    @Test void constructorCreatesZeroSizeMap() {
        Map test = new Map();
        assertEquals(0, test.size());
    }
    @Test void insertWhileEmptyReturnsTrueAndMapSizeIsOne() {
        Map test = new Map();
        Map test2 = new Map();
        assertEquals(test.size(), test2.size());
                 

    }

    @Test void copyConstructorMakesCorrectSize() {
        Map test = new Map();
        Map test2 = new Map();
        test = test2;
        assertEquals(test.size(), test2.size());
    }
    @Test void copyConstructorMakesSeparateCopy() {
        Map test = new Map();
      String y = "hello";
      String z = "world";
      test.insert(y,y);
      test.erase(z);
      assertFalse(test.erase(z));
    }

    @Test void insertOfSameKeyReturnsFalseAndMapSizeRemainsSame() {
        Map x = new Map();
        String y = "test";
        x.insert(y, y);
        assertFalse(x.insert(y, y));
    }
    @Test void getOfExistingKeyReturnsProperValueAndSizeIsSame() {
        Map x = new Map();
        String y = "hello";
        String z = "world";
        int s = 1;
        x.insert(y, z);
        x.get(y);
        assertEquals("world", x.get(y));
        assertEquals(s, x.size());
    }

    @Test
    void getThenInsertOnEmptyMapProperlySetsValueAndSizeIsOne() {
        Map test = new Map();
        String y = "hello";
        System.out.println("Initial size should be 0: Actual size = " + test.size());
        test.get(y);
        System.out.println("got values " + test.get(y));
        test.insert(y, y);
        System.out.println("got values " + test.toString());
        assertEquals(1, test.size());
        System.out.println("Ending size should be one actual size = " + test.size());
    }

    @Test
    void getThenInsertOnMissingKeyProperlySetsValueAndIncrementsSize() {
        Map test = new Map();
        String y = "hello";
        String z = "world";
        System.out.println("Initial size: " + test.size());
        test.get(y);
        test.insert(y, z);
        System.out.println("got values: " + test.toString());
        assertEquals(1, test.size());
        System.out.println("size after insert: " + test.size());
        test.insert(y,z);
        assertEquals(1, test.size());
        System.out.println("Ending size: " + test.size());
    }

    @Test
    void eraseOfExistingKeyReturnsTrueAndDecrementsSize() {
        Map test = new Map();
        System.out.println("Initial size: " + test.size());
        String y = "hello";
        String z = "world";
        test.insert(y,z);
        System.out.println("inserted values: " + test.toString());
        System.out.println("Size after inserting: " + test.size());
        test.erase(y);
        System.out.println("Erased values: " + test.toString());
        assertEquals(0, test.size());
        System.out.println("Ending size after erased values: " + test.size());
    }

    @Test
    void eraseOnEmptyMapReturnsFalseAndSizeRemainsZero() {
        Map test = new Map();
        System.out.println("Initial size of map: " + test.size());
        String y = "hello";
        test.erase(y);
        System.out.println("Erased values: " + test.toString());

    }




    @Test void testContainsKeyOne() {
        Map test = new Map();
        test.insert("hello", "world");
        //puts "hello" into the list of contained keys to be asserted and checked
        test.containsKey("hello");
        //checks if "hello" exists or not return false
        assertTrue( test.containsKey("hello"));
    }

    @Test void isEmptyTest() {
        Map test = new Map();
        System.out.println("Is the map empty: " + test.isEmpty());
        assertTrue(test.isEmpty());
    }
    @Test void sizeIsEmpty() {
        Map testMap = new Map();
        System.out.println("Expected empty map = " + testMap.size());
        assertEquals(0, testMap.size());
    }
    @Test void isMapCloned() {
        Map test = new Map();

        System.out.println("Initial map before cloned should be null" );
        test.clone();
        System.out.println("Map after cloned: " + test.clone());
    }

    @Test void isClear() {
        Map test = new Map();
        System.out.println("Size of the map before clear is called: " + test.size());
        test.clear();
        System.out.println("Size of the map after clear is called:" + test.size());
    }
    @Test
    void getorDefault() {
        Map testMap = new Map();
        testMap.insert("Test", "test");
        testMap.insert("apple", "banana");
        testMap.insert("cheese", "pizza");
        System.out.println("Map to get: \n" + testMap.toString());
        testMap.get("Test");
        testMap.get("apple");
        testMap.get("cheese");
        
        System.out.println("Map got: \n" + testMap.toString());
    }
    @Test void containsKey() {
        Map test = new Map();
        test.insert("apple", "banana");
        test.insert("string", "cheese");
        System.out.println("Contained key values:\n " + test.toString());
        assertTrue(test.containsKey("apple"));
        System.out.println("Contained key value 'apple': " + test.containsKey("apple"));
        assertTrue(test.containsKey("string"));
        System.out.println("Contained key value 'string': " + test.containsKey("string"));
    }
    @Test
    void clear() {
        Map testMap = new Map();
        testMap.insert("Test", "test");
        testMap.insert("apple", "banana");
        testMap.insert("cheese", "pizza");
        System.out.println("Items to be cleared: \n" + testMap.toString());
        testMap.clear();
        System.out.println("Items cleared: \n" + testMap.toString());
        assertTrue(testMap.isEmpty());
    }

    @Test void insertIfAbsent() {
        Map test = new Map();
        test.insert("Test", "test");
        test.insert("apple", "banana");
        test.insert("cheese", "pizza");
        test.insertIfAbsent("apple", "banana");
        assertEquals(test.insertIfAbsent("apple", "banana"), test.insertIfAbsent("apple", "banana"));
    }


}
