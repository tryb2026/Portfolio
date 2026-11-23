/** CS515 Assignment 7L

 Name: Tim Rybecky

 Section: 2

 Date: 10/25/2022

 Collaboration Declaration:

 Collaboration: <anyone who may have helped that wasn’t an instructor or TA>

 */
package set;
import java.util.HashMap;
import java.util.Map;

public class DisjointSet<T extends Comparable<T>> {

	Map<T, T> parents;
	Map<T, Integer> depths;

	public DisjointSet() {
		parents = new HashMap<T, T>();
		depths = new HashMap<T, Integer>();
	}

	/**
	 * Creates a singleton from the parameter.
	 */
	public void createSet(T _t) {
        // TO IMPLEMENT
		//creates a new set that contains only T values
		//if the set is null create a new T value
		//new set of data that contains the values of T
		parents.put(_t, _t);
		depths.put(_t, 0);

	}

	/**
	 * Finds and returns the representative of the set which contains the
	 * parameter. Implements path compression.
	 */
	public T findSet(T _t) {
		//TO IMPLEMENT
		//if _t is not the parent get _t
		if ( _t != parents.get(_t)) {
			//put parents _t inside the parent
			parents.put(_t, findSet(parents.get(_t)));
		}
		//return the parents _t value
		return parents.get(_t);
	}

	/**
	 * Combines the sets which contain the parameters.
	 */
	public void unionSets(T _u, T _v) {
	    //TO IMPLEMENT
		//merge the set that contains u with the set that contains v (create the union)
		//union for the _u value
		T union = findSet(_u);
		//value for _v
		T val = findSet(_v);
		//if the union is equal to val
		if (union == val) {
			//return null
			return;
			//compare the _u and _v depths
		} else if (depths.get(union) > depths.get(val)) {
			//put together the _v and _u parents
			parents.put(val, union);
		} else {
			//put the union and the val to the parent
			parents.put(union, val);
			//if the depths of the union and the val are equal
			if (depths.get(union) == depths.get(val)) {
				//add one to the val of depths
				depths.put(val, depths.get(val) + 1);
			}
		}
	}
}
