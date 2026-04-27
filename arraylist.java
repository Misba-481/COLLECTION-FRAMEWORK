import java.util.ArrayList;

public class arraylist {
    public static void main(String[] args) {

        ArrayList<Integer> marks = new ArrayList<>();

        // Add marks
        marks.add(99);
        marks.add(85);
        marks.add(92);
        marks.add(95);
        marks.add(97);

        // Insert at index 2
        marks.add(2, 80);

        // Update value at index 1
        marks.set(1, 75);

        // Remove by index (removes element at position 3)
        marks.remove(3);

        // Remove by value (removes mark 97)
        marks.remove(Integer.valueOf(97));

        // Print final list
        System.out.println("Final Marks: " + marks);
    }
}