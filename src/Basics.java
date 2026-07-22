import java.util.Arrays;

public class Basics {

    // method
    static void abc(String fname){ // static means method belongs to the main class
        System.out.println("abc" + fname);
    }

    public static void main(String[] args) {
        System.out.println("-----Java Basics-----");
        String a = "Harsh";
        int b = 20;
        float count = 20.0f;
        char d = 'a';
        boolean eee = true;
        // Primitive Datatypes = byte, short, int, long, float, double, boolean and char
        // Non-primitive datatypes = String, Arrays and Classes

        if (b == count) System.out.println(b);
        for (int i=0;i<b;i++) System.out.println(i);
        while (count <= 3) {System.out.println("Harsh");}
        do {
            System.out.println("Count is: " + count);
            count++;
        } while (count <= 3);

        abc("Harsh"); // calling method

        int[] array = {1,2,3,4,5}; // 1D
        int[][] array1 = {{1,2,3,4,5},{4,5,6}}; // 2D

        // String
        System.out.println("array1: " + Arrays.toString(array1));
        // String Builder is mutable
        StringBuilder sb = new StringBuilder("Harsh");
        sb.append(" Bahiram");

        // Class & Objects
        class Harsh{
            int c = 5;
        }
        Harsh h = new Harsh();
        System.out.println("h: " + h);

        // Exception Handling
        try{
            int[] nums = {1,2,3,4,5};
            System.out.println(nums[10]);
        } catch (Exception e){
            System.out.println("Crashed");
        } finally {
            System.out.println("finally");
        }
    }
}
