import java.util.Arrays;

class Arrays5 {
    public static void main(String[] args) {

        String[] workerIds = new String[5];

        Arrays.setAll(workerIds, i -> "worker-" + i);

        System.out.println(Arrays.toString(workerIds));
    }
}