import java.util.*;

public class Code_09_Collections {
    public static void main(String[] args) {
        // List Collection-1 (ArrayList)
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
            System.out.println("Found Tony!");
        else
            System.out.println("Tony is Missing!");

        names.clear(); // removes all elements

        // List Collection-2 (Linked List)
        LinkedList<String> subjects = new LinkedList<>();

        subjects.add("C");
        subjects.add(1, "C++");
        subjects.add("DAA");
        subjects.set(2, "DSA");
        subjects.addFirst("Python"); // adds at the first position of linked list
        subjects.addLast("Java"); // adds at the last position of linked list

        System.out.println("\nInitial Linked List : " + subjects);

        // displays first el
        System.out.println("First Element in subjects : " + subjects.getFirst());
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

        // List Collection-3 (Vector)
        Vector<Integer> oddNo = new Vector<>();

        oddNo.add(1);
        oddNo.add(1, 3);
        oddNo.addElement(5);
        oddNo.add(8);
        oddNo.set(3, 7);
        oddNo.addElement(9);
        oddNo.addElement(11);

        System.out.println("\nInitial Vector : " + oddNo);
        System.out.println("First Element of oddNo : " + oddNo.firstElement());
        System.out.println("Last Element of oddNo : " + oddNo.lastElement());
        oddNo.removeElement(3);
        System.out.println("Does oddNo conatins 20? " + oddNo.contains(20));
        System.out.println("oddNo element at index 1 : " + oddNo.elementAt(1));
        System.out.println("Element at index 2 : " + oddNo.get(2));
        System.out.println("Size of oddNo : " + oddNo.size());
        System.out.println("Capacity (alloted slots) of oddNo : " + oddNo.capacity());

        oddNo.remove(oddNo.indexOf(7)); // removes the value with the help of idx
        oddNo.remove(Integer.valueOf(1)); // directly removes the value

        System.out.println("Final Vector : " + oddNo);
        oddNo.clear();
        System.out.println("is OddNo Empty? " + oddNo.isEmpty());

        // Set Collection-1 (HashSet - This might contains random-order)
        Set<Integer> evenSet = new HashSet<>();

        evenSet.add(2);
        evenSet.add(2); // duplicate is not added automatically
        evenSet.add(4);
        evenSet.add(6);
        evenSet.remove(4);
        evenSet.add(null); // allows one null value

        System.out.println("\nDoes HashSet Conatains null? " + evenSet.contains(null));
        System.out.println("Size of EvenSet : " + evenSet.size());
        System.out.println("Elements of EvenSet : " + evenSet);
        evenSet.clear();
        System.out.println("Is evenset empty? " + evenSet.isEmpty());

        // Set Collection-2 (LinkedHashSet - This follows an order-wise way of elements)
        Set<Integer> primeSet = new LinkedHashSet<>();

        primeSet.add(2);
        primeSet.add(3);
        primeSet.add(2); // ignored
        primeSet.add(7);
        primeSet.add(5);

        System.out.println("\nInitial LinekedHashSet : " + primeSet);
        System.out.println("Does Contains 7? " + primeSet.contains(7));
        System.out.println("Size of primeSet : " + primeSet.size());
        primeSet.remove(2);
        System.out.println("\nFinal LinkedHashSet : " + primeSet);
        primeSet.clear();
        System.out.println("Is the primset Empty? " + primeSet.isEmpty());

        // Set Collection-3 (TreeSet - This Follows a ascending-order of arrangement)
        // It Uses Red-Black Tree of Implemenation
        // Time Complexity : O(log n)
        TreeSet<Integer> tens = new TreeSet<>();

        tens.add(10);
        tens.add(20);
        tens.add(40);
        tens.add(30);
        tens.add(50);

        System.out.println("\nInitial TreeSet : " + tens);
        System.out.println("Size of TreeSet : " + tens.size());
        System.out.println("Smallest Element in TreeSet : " + tens.first());
        System.out.println("Largest Element in TreeSet : " + tens.last());
        // display immediate element lower than the val
        System.out.println("Lower Element then 30 in TreeSet : " + tens.lower(30));
        // display immediate element higher than the val
        System.out.println("Higher Element then 30 in TreeSet : " + tens.higher(30));
        // Deletes the First Element
        System.out.println("Deleted First Element of TreeSet : " + tens.pollFirst());
        // Deletes the Last Element
        System.out.println("Deleted Last Element of TreeSet : " + tens.pollLast());
        System.out.println("Reversed TreeSet : " + tens.descendingSet()); // reverse-order

        // Map Collection-1 (HashMap - stores in key-value pairs)
        // null keys with multiple null values are allowed
        // it has no insertion order
        Map<Integer, String> studentData = new HashMap<>(); // [roll, name]

        studentData.put(699, "Tharun");
        studentData.put(576, "Bhargav");
        studentData.put(283, "prahassha");
        studentData.put(null, "Unknown Student");
        studentData.put(978, null);

        System.out.println("\nInitial students Data : " + studentData);
        System.out.println("The student with registration Number 699 : " + studentData.get(699));
        studentData.remove(283);
        System.out.println("Do we have a student with reg No 283? " + studentData.containsKey(283));
        System.out.println("Do we have a student named Bhargav? " + studentData.containsValue("Bhargav"));
        // returns all keys
        System.out.println("Registration Numbers of students : " + studentData.keySet());
        // returns all values
        System.out.println("Names of the Students : " + studentData.values());

        System.out.println("Students Data : ");
        if (!studentData.isEmpty())
            System.out.println("Reg No and Name : " + studentData.entrySet());

        // Map Collection-2 (HashTable)
        // 1) null key-value pairs are not allowed.
        // 2) It doesn't guarantee a sorted order.
        Map<Integer, Integer> stock = new Hashtable<>(); // [product_id, cost]

        stock.put(1001, 300);
        stock.put(1002, 500);
        stock.put(1003, 999);
        stock.put(1004, 679);

        // prints whole key-value pairs of hashtable
        System.out.println("\nInitial HashTable of Stock : " + stock.entrySet());
        // prints all key values
        System.out.println("All Product-ID's in HashTable : " + stock.keySet());
        // prints all products prices
        System.out.println("All Product Prices in HashTable : " + stock.values());
        System.out.println("Do we have product with id 1003? " + stock.containsKey(1003));
        System.out.println("Do we have a product with cost 499? " + stock.containsValue(499));
        stock.remove(1003);
        stock.remove(1004, 679); // [key, value]
        System.out.println("The Value at index 1 : " + stock.get(1001));
        System.out.println("Size of Stocks currrently : " + stock.size());
        System.out.println("Final Hash-Table of Stock : " + stock);

        // Map Collection-3 (LinkedHashMap)
        // It prevents Insertion Order
        Map<Integer, String> menu = new LinkedHashMap<>(); // [item_id, item_name]

        menu.put(101, "Dosa");
        menu.put(103, "Idli");
        menu.put(102, "puri");
        menu.put(104, "rice");

        System.out.println("\nMenu of Restaurant : " + menu.entrySet());
        System.out.println("All Items in Menu : " + menu.values());
        System.out.println("All Product Id's in Menu : " + menu.keySet());
        System.out.println("Does menu has a product with id 102? " + menu.containsKey(102));
        System.out.println("Does menu have Item named Chapathi? " + menu.containsValue("Chapathi"));
        menu.remove(104);
        System.out.println("Product Name at Id-101 : " + menu.get(101));
        System.out.println("Size of Menu : " + menu.size());
        System.out.println("Final Menu of Restaurant : " + menu);

        // Map Collection-4 (TreeMap)
        // It prevents insertion order and sorts keys in ascending order.
        // This uses Black Red Tree and has time complexity of o(log n).
        TreeMap<Integer, String> employees = new TreeMap<>();

        employees.put(201, "Arjun");
        employees.put(203, "Bhaskar");
        employees.put(202, "Aruna");

        System.out.println("\nEmployees List : " + employees.entrySet());
        // Return the First key of employee (at the start)
        System.out.println("First Id in Employees : " + employees.firstKey());
        // Return the Last key of employee (at the end)
        System.out.println("Last Id in Employees : " + employees.lastKey());
        // Return the first Entry of employee (first key-value pair)
        System.out.println("First Employee Data in Employees : " + employees.firstEntry());
        // Returns Value less than key
        System.out.println("Lower Key (< 203) : " + employees.lowerKey(203));
        // Returns Value greater than key
        System.out.println("Higher Key (> 202) : " + employees.higherKey(202));
        // Returns the data of key-value pairs that are less than key
        System.out.println("Head Map (< 202) : " + employees.headMap(202));
        // Returns the data of key-value pairs that are greater than or equal to key
        System.out.println("Tail Map (>= 202) : " + employees.tailMap(202));
        // Returns the reverse order of the map
        System.out.println("Reversed Employees List : " + employees.descendingMap());

        employees.remove(202);
        System.out.println("Final Employees List : " + employees);

        // Queue Collection-1 (Priority Queue)
        // It Sortes the inserted elements in the order of their Priority
        // (Natural-Ordering).
        // In this case, it offers first letter alphabatical order of string variables.
        Queue<String> q = new PriorityQueue<>(); // Default : min-Heap

        // min-Heap Tree:
        // "Garuda" <-- index 0 (root = highest priority / smallest)
        // / \
        // "Varadha" "Salaar" <-- indexes 1 and 2 (both > "Garuda")
        // /
        // "Yash" <-- index 3 (> "Varadha")

        q.offer("Yash");
        q.offer("Garuda");
        q.offer("Salaar");
        q.offer("Varadha");

        System.out.println("\nInitial Priority Queue : " + q);

        System.out.println("Peek Element in Priority Queue : " + q.peek());
        System.out.println("Deleted Element in Prioirity Queue : " + q.poll());
        q.remove();
        System.out.println("Final Priority Queue : " + q);
        System.out.println("Size of Priority Queue : " + q.size());

        // Max-Heap in Priority Queue
        Queue<String> pq = new PriorityQueue<>(Collections.reverseOrder()); // max-Heap

        pq.offer("Yash");
        pq.offer("Garuda");
        pq.offer("Salaar");
        pq.offer("Varadha");

        System.out.println("\nInitial Priority Queue (Max-Heap) : " + pq);

        System.out.println("Peek Element (Max-Heap): " + pq.peek());
        System.out.println("Deleted Element (Max-Heap) : " + pq.poll());
        pq.remove();
        System.out.println("Final Priority Queue (Max-Heap) : " + pq);
        System.out.println("Size of Priority Queue (Max-Heap) : " + pq.size());

        // Queue Collection-2 (Array Deque)
        // It is a resizable double-ended queue
        // It allows insertion and deletion for both front and rear positions

        ArrayDeque<String> movies = new ArrayDeque<>();

        movies.add("Avatar");
        movies.add("Terminator");
        movies.addFirst("Avengers: Endgame"); // adds at front of queue
        movies.addLast("Avatar-2"); // adds at rear of queue

        System.out.println("\nInitial Movies List : " + movies);
        movies.removeFirst(); // removes front element
        movies.removeLast(); // removes rear element
        // Return the Front Element
        System.out.println("Peek Front Element in movies : " + movies.peekFirst());
        // Return the Rear Element
        System.out.println("Peek Last Element in movies : " + movies.peekLast());
        if (!movies.isEmpty())
            System.out.println("Final Movies List : " + movies);

        // Iterator
        LinkedList<Integer> nums = new LinkedList<>();

        nums.add(10);
        nums.add(20);
        nums.add(32);
        nums.add(40);

        Iterator<Integer> it = nums.iterator();
        System.out.println("\nElement in nums (Using Iterator) : ");
        // hasNext() --> checks if we have a next el
        while (it.hasNext())
            System.out.println(it.next()); // next() --> returns that next el

        // remove a element using iterator
        // Using the iterator's remove method performs the removal through
        // the iterator and avoids the usual ConcurrentModificationException
        // caused by structurally modifying a collection directly during its fail-fast
        // iteration.
        it = nums.iterator();

        while (it.hasNext()) {
            int n = it.next();
            if (n == 40)
                it.remove();
        }

        System.out.println("\nCurrent List after Deletion : " + nums);

        // Accessing a Map using Iterator
        Iterator<Map.Entry<Integer, String>> it1 = studentData.entrySet().iterator();

        while (it1.hasNext()) {
            Map.Entry<Integer, String> m = it1.next();

            System.out.println(m.getKey() + " : " + m.getValue());
        }

        // Collection Utility Classes

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(12);
        numbers.add(14);
        numbers.add(15);
        numbers.add(13);

        System.out.println("\nNumbers List (Before Sorting) : " + numbers);

        Collections.sort(numbers); // collections obj --> sort()
        // descending sorting order
        // Collections.sort(numbers, Collections.reverseOrder());

        System.out.println("Sorted Numbers : " + numbers);
        Collections.reverse(numbers);

        System.out.println("Reversed Numbers : " + numbers);
        System.out.println("Maximum Element in numbers List : " + Collections.max(numbers));
        System.out.println("Minimum Element in numbers List : " + Collections.min(numbers));

        Collections.shuffle(numbers); // randomly arranges the elements

        System.out.println("Shuffled numbers List : " + numbers);

        Collections.sort(numbers);

        // Searches for a element in list and finds returns it's idx (for true case)
        int idx = Collections.binarySearch(numbers, 14);
        // for false case --> return negative value
        int idx1 = Collections.binarySearch(numbers, 40);

        System.out.println("Element 14 is present in list at index : " + idx);
        System.out.println("Element 40 is present in list at index : " + idx1);

        ArrayList<Integer> twins = new ArrayList<>();

        twins.add(10);
        twins.add(10);
        twins.add(10);
        twins.add(20);
        twins.add(20);
        twins.add(30);
        twins.add(30);

        System.out.println("Count of element 10 is present in twins list : " +
                Collections.frequency(twins, 10));

        Collections.swap(twins, 0, 3); // swaps two elements of specific idx's

        System.out.println("Current twins list : " + twins);

        Collections.fill(twins, -1); // replaces every element in list with a value

        System.out.println("Current twins list : "+twins);

        List<Integer> src = Arrays.asList(10, 20, 30);
        List<Integer> dest = Arrays.asList(0, 0, 0);

        Collections.copy(dest, src); // (to, from)

        System.out.println("Elements in dest List : "+dest);

        List<Integer> a = new ArrayList<>(Arrays.asList(1,2,3,4));

        Collections.rotate(a, 2); // rotates at index 2

        System.out.println("Elements of a : "+a);
    }
}
