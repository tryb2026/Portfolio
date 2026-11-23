
import java.util.ArrayList;
import java.util.Random;

import static mystery.Sorts.*;

public class Detective {

    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>();
        Random rand = new Random(0);
        long start, end;
        double elapsed;

        for(int i = 0; i < 500; i++) {
            arr.add(rand.nextInt(1001));
        }

        System.out.println("original:");
        System.out.println(arr.toString());

        start = System.nanoTime();

        mysterySort4(arr, -1);

        //interrupt sort after time elapse 150 microseconds
        //mysterySort1(arr, 150);

        end = System.nanoTime();

        elapsed = (end - start) / 1000.0;


        System.out.println("Total elapsed time: " +
                           elapsed +
                           " microseconds.");

        System.out.println("current:");
        System.out.println(arr.toString());

    }
}
