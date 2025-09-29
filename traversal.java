import java.util.ArrayList;
import java.util.Iterator;

public class traversal{
    public static void main(String[] args) {
        // Creating and populating the ArrayList
        ArrayList<String> names = new ArrayList<>();
        names.add("Rahul");
        names.add("raj");
        names.add("deepak");
        names.add("dip");
        names.add("Rashi");

        // Accessing elements
        System.out.println("Full list: " + names);
        System.out.println("First element: " + names.get(0));
        System.out.println("Second element: " + names.get(1));

        // List operations
        System.out.println("Size of the list: " + names.size());
        System.out.println("Contains 'Rahul'? " + names.contains("Rahul"));
        System.out.println("Is the list empty? " + names.isEmpty());


        names.set(2, "Subhi"); //
        System.out.println("Updated list: " + names);


        System.out.println("\nTraversal using for loop:");
        for (int i = 0; i < names.size(); i++) {
            System.out.println("Index " + i + ": " + names.get(i));
        }


        System.out.println("\nTraversal using for-each loop:");
        for (String name : names) {
            System.out.println("Name: " + name);
        }


        System.out.println("\nTraversal using Iterator:");
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            System.out.println("Iterated name: " + iterator.next());
        }
    }
}