import java.util.Arrays;

class Arrays6 {


    public static void main(String[] args) {

        Object[][] a = {
            {"John", 20, 85.5},
            {"Ram", 21, new Object[]{10, 20}}
        };

        Object[][] b = {
            {"John", 20, 85.5},
            {"Ram", 21, new Object[]{10, 20}}
        };

        System.out.println("Equal: " + Arrays.deepEquals(a, b));
        System.out.println("Digest A: " +  Arrays.deepHashCode(a));
        System.out.println("Digest B: " +  Arrays.deepHashCode(b));

        System.out.println("Same digest: " +(Arrays.deepHashCode(a) == Arrays.deepHashCode(b)));
    }
}