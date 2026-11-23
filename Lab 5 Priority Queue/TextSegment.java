/** CS515 Lab 5L

File: PQueue.java

Name: Timothy (Tim) Rybecky

Section: 

Date: 3/9/2023

Collaboration Declaration:

Lab Partner: <none>

Collaboration: <none>

*/


public class TextSegment implements Comparable<TextSegment>{
    private String _text;
    private int _order;

    TextSegment(int order, String text) {
        _text = text;
        _order = order;
    }

    @Override
    public String toString() { return _text; }

    @Override
    public int compareTo(TextSegment other) {
        int firstValue = 1;
        int secondValue = -1;
        int third = 0;
        if (_order > other._order) {
            return firstValue;
        } else if (_order < other._order) {
            return secondValue;
        } else {
            return third;
        }
    }
}
