import java.util.*;

public class Code_10_Collections {
    public static void main(String[] args) {
        // List Collection-1
        List<String> names = new ArrayList<>();
        // (or)
        // ArrayList<String> names = new ArrayList<>();

        names.add("Arun"); // add directly to arrayList
        names.add(1, "Bob"); // adds with (idx, val)
        names.add("Bucky");
        names.add("CaptionSon");
        names.add("Doom");

        System.out.println("Element at index 2 : " + names.get(2)); // gets a value at idx

        names.remove(3); // removes a value at idx

        names.set(3, "Tony"); // set a value at idx with (idx, val)

        System.out.print("Names List : ");
        System.out.println(names);
        System.out.println("Number of Names : " + names.size());

        if (names.contains("Tony"))
            System.out.println("\nFound Tony!");
        else
            System.out.println("\nTony is Missing!");

        names.clear(); // removes all elements

        // List Collection-2
        LinkedList<String> subjects = new LinkedList<>();

        subjects.add("C");
        subjects.add(1, "C++");
        subjects.add("DAA");
        subjects.set(2, "DSA");
        subjects.addFirst("Python"); // adds at the first position of linked list
        subjects.addLast("Java"); // adds at the last position of linked list

        System.out.println("\nInitial Linked List : " + subjects);

        // displays first el
        System.out.println("\nFirst Element in subjects : " + subjects.getFirst());
        // displays last el
        System.out.println("Last Element in subjects : " + subjects.getLast());
        System.out.println("Element at Index 2 : " + subjects.get(2));
        System.out.println("Contains Java (True or False) : " + subjects.contains("Java"));
        System.out.println("Peek Element (The Head) : " + subjects.peek());
        subjects.poll(); // Removes Head and keeps next el
        System.out.println("Peek Element Now : " + subjects.peek());

        subjects.removeFirst(); // removes first el
        subjects.removeLast(); // removes last el
        System.out.println("Final Linked List : " + subjects);

        System.out.println("Subjects Size : " + subjects.size());
        subjects.clear();
        System.out.println("Is Subjects empty : " + subjects.isEmpty());

        // List Collection-3
        Vector<Integer> oddNo = new Vector<>();

        oddNo.add(1);
        oddNo.add(1, 3);
        oddNo.add(5);
        oddNo.add(8);
        oddNo.set(3, 7);

        System.out.println("\nInitial Vector : " + oddNo);
        System.out.println("First Element of oddNo : " + oddNo.firstElement());
        System.out.println("Last Element of oddNo : " + oddNo.lastElement());
        System.out.println("Does oddNo conatins 20? " + oddNo.contains(20));
        System.out.println("Element at index 2 : " + oddNo.get(2));
        System.out.println("Size of oddNo : " + oddNo.size());
        System.out.println("Capacity (alloted slots) of oddNo : " + oddNo.capacity());

        oddNo.remove(oddNo.indexOf(3)); // removes the value with the help of idx
        oddNo.remove(Integer.valueOf(3)); // directly removes the value

        System.out.println("\nFinal Vector : " + oddNo);
        oddNo.clear();
        System.out.println("is OddNo Empty? " + oddNo.isEmpty());

        // Set Collection-1
        Set<Integer> evenSet = new HashSet<>();

        evenSet.add(2);
        evenSet.add(2); // duplicate is not added automatically
        evenSet.add(4);
        evenSet.add(6);
        evenSet.remove(4);

        System.out.println("Does HashSet Conatains 30? " + evenSet.contains(30));
        System.out.println("Size of EvenSet : " + evenSet.size());
        System.out.println("\nElements of EvenSet : " + evenSet);
        evenSet.clear();
        System.out.println("\nIs evenset empty? " + evenSet.isEmpty());

        // Set Collection-2 (This follows an order-wise way of elements)
        Set<Integer> primeSet = new LinkedHashSet<>();

        primeSet.add(2);
        primeSet.add(3);
        primeSet.add(2); // ignored
        primeSet.add(5);
        primeSet.add(7);

        System.out.println("\nInitial LinekedHashSet : " + primeSet);
        System.out.println("Does Contains 7? " + primeSet.contains(7));
        System.out.println("Size of primeSet : " + primeSet.size());
        primeSet.remove(2);
        System.out.println("\nFinal LinkedHashSet : " + primeSet);
        primeSet.clear();
        System.out.println("Is the primset Empty? " + primeSet.isEmpty());

        // Set Collection-3 (This Follows a ascending-order of arrangement)
        TreeSet<Integer> tens = new TreeSet<>();

        tens.add(10);
        tens.add(20);
        tens.add(30);
        tens.add(40);
        tens.add(50);

        System.out.println("\nInitial TreeSet : "+tens);
        System.out.println("Size of TreeSet : "+tens.size());
        System.out.println("Smallest Element in TreeSet : "+tens.first());
        System.out.println("Largest Element in TreeSet : "+tens.last());
        System.out.println("Lower Element then 30 in TreeSet : "+tens.lower(30));
        System.out.println("Higher Element then 30 in TreeSet : "+tens.higher(30));
        System.out.println("Reversed TreeSet : "+tens.descendingSet());

        // Map Collection-1
        
    }
}
