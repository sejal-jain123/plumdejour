// Java Program to sort LinkedHashSet elements
// in descending order

// Importing java generic libraries
import java.util.*;
import java.io.*;

// Class
public class GFG {

    // Main driver method
    public static void main(String[] args)
    {
        // Creating and Initializing LinkedHashSet
        Set<Integer> linkhasset
            = new LinkedHashSet<Integer>();

        // Adding elements to above LinkedHashSet
        // Custom inputs
        linkhasset.add(26);
        linkhasset.add(23);
        linkhasset.add(24);
        linkhasset.add(21);
        linkhasset.add(25);
        linkhasset.add(22);

        // TreeSet storing elements in descending order by
        // adding all elements of HashSet in reverse order
        TreeSet<Integer> ts
            = new TreeSet<>(Collections.reverseOrder());

        // Add all elements from LinkedHashSet to TreeSet
        ts.addAll(linkhasset);

        // Print all elements of TreeSet
        System.out.println("Element in descending order : "
                           + ts);
    }
}
