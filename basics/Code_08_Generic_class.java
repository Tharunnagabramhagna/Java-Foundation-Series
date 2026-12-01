// A Generic Class is a class that can work with different data types using a 
// single class definition.

import java.util.List;
import java.util.Arrays;

interface container<T> {
    void add(T item);
}

class StringContainer implements container<String> {
    public void add(String item) {
        System.out.println("\nItem : " + item);
    }
}

class Parent<T> {
    T data;

    Parent(T data) {
        this.data = data;
    }
}

class child<T> extends Parent<T> {
    child(T data) {
        super(data);
    }

    void show() {
        System.out.println("Data : " + data);
    }
}

class Print<T> {
    T value;

    void setvalue(T value) {
        this.value = value;
    }

    void display() {
        System.out.println("Value : " + value);
    }
}

class Pair<K, V> extends Print<V> { // [key, value]
    K key;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    void show() {
        System.out.println("Key : " + key + "\nValue : " + value);
    }
}

public class Code_08_Generic_class {
    // <?> --> wildcard arguments
    // 1) Unbounded Wildcard --> <?>
    // 2) Upper-Bounded Wildcard --> <? extends Number>
    // 3) Lower-Bounded Wildcard --> <? super Integer>
    static void printList(List<?> list) {
        System.out.println("\nList Elements : ");
        for (Object val : list)
            System.out.print(val + " ");
        System.out.println();
    }

    // Number --> Integer, double, float
    static double sum(List<? extends Number> list) {
        double total = 0;

        for (Number val : list)
            total += val.doubleValue();

        return total;
    }

    // Comparable --> Class
    // This is a return Type function (Generic Method)
    static <T extends Comparable<T>> T findLargest(T[] arr) {
        T max = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i].compareTo(max) > 0) // +ve value --> true
                max = arr[i];
        }

        return max;
    }

    // Generic Method
    static <T> void printData(T data) {
        System.out.println("Data : " + data);
    }

    public static void main(String[] args) {
        // Generic Class
        Print<Integer> p1 = new Print<>();

        p1.setvalue(12);
        p1.display();

        Print<String> s1 = new Print<>();

        s1.setvalue("Java is a programming language.");
        s1.display();

        // Generic Class with two type parameters
        Pair<Integer, String> P1 = new Pair<>(1, "Tharun");

        P1.show();

        // wildcard arguments
        List<Integer> l1 = Arrays.asList(1, 2, 3);
        List<String> l2 = Arrays.asList("apple", "banana", "cherry");

        printList(l1);
        printList(l2);

        System.out.println();

        printData(50);
        printData("Java");

        // Generic class Interface
        StringContainer sc1 = new StringContainer();

        sc1.add("Book");

        // generic class heirarchies
        child<String> obj = new child<>("Inheritied");
        obj.show();

        Integer[] arr = { 10, 20, 30, 40, 50 };
        String[] vowels = { "a", "e", "i", "o", "u" };

        // Generic Method using Comparable Class
        System.out.println("Largest Element in arr : " + findLargest(arr));
        System.out.println("Largest word in words : " + findLargest(vowels));

        List<Double> nums = Arrays.asList(1.2, 1.3, 1.4, 1.5);
        List<Float> consts = Arrays.asList(3.14f, 9.8f, 6.023f);

        // Upper-bounded wlidcard
        System.out.println("Total Sum of Nums : " + sum(nums));
        System.out.println("\nTotal Sum of consts : " + sum(consts));
    }
}
