/** CS515 Lab 7L

File: DisjointSet.java

Name: Timothy (Tim) Rybecky

Section: 1

Date: 3/23/23

Collaboration Declaration:

Lab Partner: <none>

Collaboration: <none>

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
		createParent(_t);
		createDepth(_t);
	}

	private void createParent(T _t) {
		parents.put(_t, _t);
	}

	private void createDepth(T _t) {
		depths.put(_t, 0);
	}

	private T getParent(T _t) {
		if (_t != parents.get(_t)) {
			parents.put(_t, findSet(parents.get(_t)));
		}
		return parents.get(_t);
	}

	/**
	 * Finds and returns the representative of the set which contains the
	 * parameter. Implements path compression.
	 */

	public T findSet(T _t) {
		// TO IMPLEMENT

		return getParent(_t);
	}

	/**
	 * Combines the sets which contain the parameters.
	 */
	public void unionSets(T _u, T _v) {
		// TO IMPLEMENT

		findUnionSet(_u, _v);
	}

	private void findUnionSet(T _u, T _v) {
		T u = findSet(_u);
		T v = findSet(_v);
		if (u == v) {
			return;
		} else if (depths.get(u) > depths.get(v)) {
			parents.put(v, u);
		} else {
			parents.put(u, v);
			if (depths.get(u) == depths.get(v)) {

				depths.put(v, depths.get(v) + 1);
			}
		}
	}
}
