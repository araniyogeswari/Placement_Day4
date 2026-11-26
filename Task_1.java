import java.util.ArrayList;
public class Task_1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Rahul");
        list.add("Arun");
        list.add("Priya");
        list.add("Sneha");
        list.add("Kiran");
        list.add("Ravi");
        list.add("Divya");
        list.add("Suresh");
        list.add("Anjali");
        list.add("Vijay");
        System.out.println("Student Names:");
        for (String name : list) {
            System.out.println(name);
        }
        list.add(2, "Arani");
        System.out.println("\nAfter Adding Student:");
        System.out.println(list);
        list.remove("Ravi");
        System.out.println("\nAfter Removing Ravi:");
        System.out.println(list);
        list.set(0, "Rahul Kumar");
        System.out.println("\nAfter Updating Student Name:");
        System.out.println(list);
        if (list.contains("Priya")) {
            System.out.println("\nPriya is found in the list.");
        } else {
            System.out.println("\nPriya is not found in the list.");
        }
        System.out.println("\nTotal Number of Students: " + list.size());
    }
}
