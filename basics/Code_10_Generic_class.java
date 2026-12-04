// A Generic Class is a class that can work with different data types using a 
// single class definition.

import java.util.*;

// An interface that declares one or more type parameters is called a generic interface.
interface container<T> {
    void add(T item);
}

class ShopContainer implements container<String> {
    public void add(String item) {
        System.out.println("\nItem Added successfully! Processing..");
        System.out.println("Shop Item : " + item);
    }
}

class PriceConatiner implements container<Integer> {
    public void add(Integer item) {
        System.out.println("Item Added successfully! Processing..");
        System.out.println("Total Bill : " + item + "rs\n");
    }
}

// Same Type Parameters
class Parent<T> {
    T data;

    Parent(T data) {
        this.data = data;
    }
}

class singleChild<T> extends Parent<T> {
    singleChild(T data) {
        super(data);
    }

    void show() {
        System.out.println("Data : " + data);
    }
}

// Different Type Parameters
class Child<T, U> extends Parent<T> {
    U value;

    Child(T data, U val) {
        super(data);
        value = val;
    }

    void show() {
        System.out.println("Data : " + data);
        System.out.println("value : " + value);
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

public class Code_10_Generic_class {
    // <?> --> wildcard arguments
    // 1) Unbounded Wildcard --> <?>
    // 2) Upper-Bounded Wildcard --> <? extends Type>
    // 3) Lower-Bounded Wildcard --> <? super Type>

    static void printList(List<?> list) { // unbounded wildcard
        System.out.println("\nList Elements : ");
        for (Object val : list)
            System.out.print(val + " ");
        System.out.println();
    }

    // Number --> Integer, double, float
    static double sum(List<? extends Number> list) { // upper-bounded wildcard
        double total = 0;

        for (Number val : list)
            total += val.doubleValue();

        return total;
    }

    // lower-bounded wildcard
    // Integer is a sub-Class of object, Number
    static void addNumbers(List<? super Integer> list) {
        list.add(10);
        list.add(20);
        list.add(30);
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
    // A generic method is a method that has its own type parameter.
    // The class stays completely normal, and only that specific method becomes
    // flexible.
    static <T> void printData(T data) {
        System.out.println("\nData : " + data);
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

        // unbounded wildcard
        printList(l1);
        printList(l2);

        System.out.println();

        // upper-bounded wildcard
        List<Double> l3 = Arrays.asList(1.0, 2.0, 3.0);
        List<Float> l4 = Arrays.asList(1.22f, 2.34f, 4.56f);

        System.out.println("Sum of l3 (upper-bounded wildard) : " + sum(l3));
        System.out.println("Sum of l4 (upper-bounded wildard) : " + sum(l4));

        // lower-bounded wildcard
        List<Integer> num1 = new ArrayList<>();
        List<Object> num2 = new ArrayList<>();
        List<Number> num3 = new ArrayList<>();

        addNumbers(num1);
        addNumbers(num2);
        addNumbers(num3);

        System.out.println("Lower-bounded list, num1 : " + num1);
        System.out.println("Lower-bounded list, num2 : " + num2);
        System.out.println("Lower-bounded list, num3 : " + num3);

        // Generic Method
        printData(50);
        printData("Java");

        // Generic class Interface
        ShopContainer sc1 = new ShopContainer(); // String type
        sc1.add("Book");

        PriceConatiner pc1 = new PriceConatiner(); // Integer type
        int price;
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter your bill amount : ");
        price = sc.nextInt();
        pc1.add(price);

        // generic class heirarchies
        // Type-1 : Same Type of parameters
        System.out.println("\nGeneric class heirarchies\n");
        System.out.println("Type-1");
        singleChild<String> obj = new singleChild<>("Inheritied");
        obj.show();

        // Type-2 : Different Type of paramteres
        System.out.println("Type-2");
        Child<Integer, String> student = new Child<>(101, "Rahul");
        student.show();

        Integer[] arr = { 10, 20, 30, 40, 50 };
        String[] vowels = { "a", "e", "i", "o", "u" };

        // Generic Method using Comparable Class
        System.out.println("\nLargest Element in arr : " + findLargest(arr));
        System.out.println("Largest word in words : " + findLargest(vowels));

        sc.close();
    }
}