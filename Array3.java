import java.util.Arrays;

class Array3 {
    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40, 50};
        byte[] replica = {10, 20, 35, 40, 50};

        int result = Arrays.mismatch(primary, replica);

        System.out.println("First different index: " + result);
    }
}