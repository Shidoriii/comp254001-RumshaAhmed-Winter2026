import java.util.Random;

public class PrefixAverageExperiment {

    public static void main(String[] args) {

        int[] inputSizes = {1000, 2000, 4000, 8000, 16000, 32000};

        for (int n : inputSizes) {

            double[] data = new double[n];
            Random rand = new Random();

            for (int i = 0; i < n; i++) {
                data[i] = rand.nextDouble();
            }

            long start1 = System.currentTimeMillis();
            PrefixAverage.prefixAverage1(data);
            long end1 = System.currentTimeMillis();

            long start2 = System.currentTimeMillis();
            PrefixAverage.prefixAverage2(data);
            long end2 = System.currentTimeMillis();

            System.out.println("n = " + n);
            System.out.println("prefixAverage1 time: " + (end1 - start1) + " ms");
            System.out.println("prefixAverage2 time: " + (end2 - start2) + " ms");
            System.out.println("-----------------------------------");
        }
    }
}
