import java.util.ArrayList; // Import the arraylist class\
import java.util.Collections; // for sorting

public class Arrays {
    public static void main(String args[]) {
        System.out.println("-----Arrays -----");

        // Array: Arrays are used to store multiple values in a single variable,
        // instead of declaring separate variables for each value.
        int[] arr = {1,2,3,4,5};

        // Multidimensional Array: It is an array that contains other arrays.
        // store data in rows and columns
        int[][] marr = {{1,2,3,4,5},{6,7,8,9,0}};

        // ArrayList: It is a resizable array
        // It is a part of the java.util package and implements the List interface.
        ArrayList<String> cars = new ArrayList<String>(); // Object
        // other datatypes: String, Boolean, Character, Double
        cars.add("BMW"); // insert
        cars.add(1,"Mazda"); // insert at position
        cars.get(0);
        cars.set(1,"Tata");
        cars.remove("Tata"); // or cars.remove(0);
        // cars.clear();
        Collections.sort(cars);
        System.out.println(cars.size());

        // =====Traversing=====

        // for each loop
        for (int num: arr)
            System.out.print(num + " ");

        for (int i=0; i<cars.size();i++) // for loop
            System.out.println("\n"+cars.get(i));

        for (int i=0; i<marr.length;i++){
            for (int j=0; j<marr[i].length;j++){
                System.out.print(marr[i][j] + " ");
            }
        }
    }
}
