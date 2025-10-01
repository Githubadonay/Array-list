import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        // create an ArrayList
        ArrayList<Integer> list = new ArrayList<>();
        list.add(20);
        list.add(7);
        list.add(13);
        list.add(100);
        System.out.println("List: " + list.toString());
        // remove elements from list and print the updated list
        list.remove(3);
        System.out.println("Removed index: " + list.toString());

        // Search elements in the list and print the searchIndex
        int searchIndex = list.indexOf(7);
        System.out.println("IndexOf: " + searchIndex);

        // contains
        boolean searchIndexContains = list.contains(100);
        System.out.println("Contains?:  " + searchIndexContains+ "\n");

        // create an arraylist of string and execute above operations
        List<String> String = new ArrayList<>();
        String.add("hello");
        String.add("bye");
        String.add("hi");
        String.add("halo");
        int searchIndexS = String.indexOf("halo");
        boolean searchIndexSC = String.contains("bye");
        System.out.println("ArrayList: " + String);
        System.out.println("IndexOf: " + searchIndexS);
        System.out.println("Contains bye?: " + searchIndexSC);
        String.remove("bye");
        System.out.println("Removed Index?: " + String.toString());
        boolean searchIndexSRC = String.contains("bye");
        System.out.println("Contains bye?: " + searchIndexSRC);


    }
}
