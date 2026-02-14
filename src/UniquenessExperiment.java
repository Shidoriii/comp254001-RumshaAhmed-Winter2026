import java.util.Random;

public class UniquenessExperiment {

    public static void main(String[] args) {

        testAlgorithm("unique1");
        testAlgorithm("unique2");
    }

    private static void testAlgorithm(String algorithm) {

        int low = 1000;
        int high = 200000;
        int best = 0;

        Random rand = new Random();

        while (low <= high) {
            int mid = (low + high) / 2;

            int[] data = new int[mid];
            for (int i = 0; i < mid; i++) {
                data[i] = rand.nextInt();
            }

            long start = System.currentTimeMillis();

            if (algorithm.equals("unique1")) {
                Uniqueness.unique1(data);
            } else {
                Uniqueness.unique2(data);
            }

            long end = System.currentTimeMillis();
            long time = end - start;

            if (time <= 60000) { // 1 minute
                best = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Largest n for " + algorithm + " within 1 minute: " + best);
    }
}