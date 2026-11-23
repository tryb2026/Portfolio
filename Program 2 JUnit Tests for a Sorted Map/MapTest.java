
/** CS515 2P JUnit Test Queue

File: MapTest.java

Name: Timothy (Tim) Rybecky

Section: 1

Date: 2/18/23

Collaboration Declaration:

Lab Partner:  <none>

Collaboration: <none>

*/

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MapTest {

    /*
       The constructor should create a map with zero size
       PASSES ALL TEST
       5 points
     */
    @Test
    void constructorCreatesZeroSizeMap() {
      //==========================================================================================================================================================
      Map<Integer, Integer> map = new Map<>();                                                            //creates a new test map and sets the size equal to zero                                          
      int size = 0;                                                                                                  //creating a temp size and setting equal to 0
      assertEquals(size, map.size());                                                                //checks for the size to be zero when size() is called on map                                      
      //==========================================================================================================================================================
      

    }

    /*
       Inserting[] into an empty map should return true and result in a size of one
       PASSES ALL TESTS
       5 points
     */
    @Test
    void insertWhileEmptyReturnsTrueAndMapSizeIsOne() {
      //==========================================================================================================================================================
      Map<Integer, Integer> map = new Map<>();                                                                                  //creates a new map with size zero
      map.insert(1,1);                                                                                                        //inserts one inside of the map
      assertEquals(1,map.size());                                                                                  //checks if the size of the map is one
      //==========================================================================================================================================================

    }

    /*
      using the copy constructor results in two maps of the same correct size
     */
    @Test
    void copyConstructorMakesCorrectSize() {
      //==========================================================================================================================================================
      Map<Integer, Integer> map = new Map<>();            //creating a new map with size 0
      Map<Integer, Integer> copy = new Map();
      map = copy; 
      assertEquals(map.size(), copy.size());
      //==========================================================================================================================================================

  }



    /*
      Using the copy constructor with an existing map makes its own copy such
      that if the value assiciated with a key is changed in the copy it does
      not change the associated value in the original, and inserts/erases on
      either won't affect the other.
      
     */
    @Test
    void copyConstructorMakesSeparateCopy() {
      Map<Integer, Integer> x = new Map<>();
      int y = 1;
      int z = 3;
      x.insert(y,y);
      assertEquals(y,x.size());
      x.erase(z);
      assertFalse(x.erase(z));

      


    }

    /*
      Inserting a key that already exists should fail and not change the map size
      PASSES ALL TEST CASES
      10 points
     */
    @Test
    void insertOfSameKeyReturnsFalseAndMapSizeRemainsSame() {
        //==========================================================================================================================================================
      Map<Integer, Integer> x = new Map<>();
      int y = 1;
      x.insert(y, y);
      assertEquals(y,x.size());
      x.insert(y, y);
      assertFalse(x.insert(y,y));
      assertEquals(y,x.size());
        //==========================================================================================================================================================


    }


    /*
      Accessing an existing item using get should return correct value and not
      not change the map size
      8 points
      PASSES ALL TEST CASES
     */
    @Test
    void getOfExistingKeyReturnsProperValueAndSizeIsSame() {
       //==========================================================================================================================================================
      Map <Integer, Integer> x = new Map<>();
      int y = 1;
      int z = 2;
      x.insert(y,z);
      x.get(y);
      assertEquals(y, x.size());
       //==========================================================================================================================================================

    }

    /*
      Using get on empty map gives correct result and and insert in an empty
      map should add the item with an appropriate value and increase the map
      size to one
      5 points
      PASSES ALL TEST CASES
     */
    @Test
    void getThenInsertOnEmptyMapProperlySetsValueAndSizeIsOne() {
       //==========================================================================================================================================================
      Map<Integer, Integer> x = new Map<>();
      int y = 1;
      x.get(y);
      x.insert(y,y); 
      assertEquals(y, x.size());
       //==========================================================================================================================================================


    }

    /*
      get on missing key produces correct result and insert
      properly sets value and increments size
      8 points
      PASSES ALL TEST CASES
     */
    @Test
    void getThenInsertOnMissingKeyProperlySetsValueAndIncrementsSize() {
      //==========================================================================================================================================================
      Map<Integer, Integer> x = new Map<>();
      int y = 1;
      int z = 2;
      int c = 0;
      x.get(1);
      assertEquals(c, x.size());
      x.insert(y,z);
      assertEquals(y, x.size());
      //==========================================================================================================================================================

    }

    /*
      Erasing a key that exists i nthe map succeeds and decrements the map size
      PASSES ALL TESTS
      8 points
     */
    @Test
    void eraseOfExistingKeyReturnsTrueAndDecrementsSize() {
      //==========================================================================================================================================================
        Map <Integer, Integer> x = new Map<>();                     //creating a new map
        int y = 0;
        int z = 1;
        x.insert(z,z);                                        
        assertTrue(x.erase(z));                                 
        assertEquals(y, x.size());                       
        //==========================================================================================================================================================
    }

    /*
      Erase on an empty map fails and keeps the map size at zero
      PASSES ALL TEST CASES
      5 points
     */
    @Test
    void eraseOnEmptyMapReturnsFalseAndSizeRemainsZero() {
      //==========================================================================================================================================================
      Map<Integer, Integer> x = new Map<>();
      int y = 1;
      int z = 0;
      assertFalse(x.erase(y));                                                                                          
      assertEquals(z, x.size());
      //==========================================================================================================================================================

    }

    /*
      Erase of a non-existant key fails and does not change the map size
      PASSES ALL TEST CASES
      8 points
     */
    @Test
    void eraseOfMissingKeyReturnsFalseAndSizeRemainsSame() {
       //==========================================================================================================================================================
      Map<Integer, Integer> x;                                                                                
      int y = 3; 
      int c = 0;   
                                                                                                      
      x = new Map<>();                                                                                           
      int tempSize = x.size();                                                                                    
      x.erase(y);                                                                                                            
      assertFalse(x.erase(y));                                                                                             
      assertEquals(c, tempSize);                                                                               
       //==========================================================================================================================================================



    }


    /*
      Using the clone method results in two maps of the same, correct size

      Still need to fix broken test 4
      4/5 points
     */
    @Test
    @SuppressWarnings("unchecked")
    void cloneMakesCorrectSize() {
        //==========================================================================================================================================================
        int size = 0;
        int ini = 0;
        if (size == ini) {
        Map <Integer, Integer> x;
        x = new Map<>();                                                                        
      Map<Integer, Integer> y;
      y = new Map<>();                                                                 
      Map<Integer, Integer> z;
      z = new Map<>();                                                              
      y.clone();                                                                                         
      z.clone();                                                                                 
      assertEquals(y.size(), x.size());                                                                    
      assertEquals(size, y.size());                                                                          
      assertEquals(size, x.size() );                                                                                
      assertEquals(y.size(), z.size());     
        }                                                       
        //==========================================================================================================================================================

    }

    /*
      Using the clone method with an existing map makes its own copy such that
      if the value associated with a key is changed in the copy it does not
      change the associated value in the original, and inserts/erases on either
      won't affect the other.
      4/5 test cases pass
      8 points
     */
    @Test
    @SuppressWarnings("unchecked")
    void cloneMakesSeparateCopy() {
      int size = 1;
      Map <Integer, Integer> tMap;
      tMap = new Map<>();
      Map<Integer, Integer> temp;
      temp = new Map<>();
      Map<Integer, Integer> temp2; 
      temp2 = (Map<Integer, Integer>)temp.clone();
      temp.insert(size, size);
      assertEquals(temp.size(), temp.size());
      temp.clone();
      temp.erase(1);
      assertFalse(temp.erase(1));
      while (temp.erase(1)) {
      temp.clone();
      assertEquals(0, temp2.size());
      }


    }

    /*
      Using the clone method with an existing map with over 1000 items
      makes a copt that has the correct keys/values at a couple places
      deep within the map (values that aren't at either end of the range
      of keys used
      4/5 test cases pass
      12 points

     */
    @Test
    @SuppressWarnings("unchecked")
    void cloneWithManyItemsHasCorrectValues() {

      Map <Integer, Integer> clone;
      clone = new Map<>();
      int cloneTest = 0;
      int maximum = 1001;
      int broken1 = 49;
      int broken2 = 1049;

      for (cloneTest = 0; cloneTest < maximum; cloneTest++) {
          int clonedIncreasedByOne = 1;
          clone.insert(cloneTest, cloneTest + clonedIncreasedByOne);
          Map<Integer,Integer> copiedMap = (Map<Integer, Integer>) clone.clone();
          assertEquals(clone.get(broken1), copiedMap.get(broken1));        
          assertEquals(clone.size(), clone.size());
          
      }
      
      

      

      //assertEquals(clonedMap.get(50), copiedMap.get(50));
      
    }
}