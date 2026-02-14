public class ExerciseAnalysis {

    /*
     * example1
     * Single loop from 0 to n-1
     * Each iteration does constant work.
     *
     * Running time: O(n)
     * One loop that executes n times.
     */
    public static void example1(int n) {
        for (int i = 0; i < n; i++) {
            System.out.println(i);
        }
    }

    /*
     * example2
     * Two nested loops, each running n times.
     *
     * Running time: O(n^2)
     * Outer loop runs n times.
     * Inner loop runs n times for each outer iteration.
     * Total = n * n = n^2.
     */
    public static void example2(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println(i + " " + j);
            }
        }
    }

    /*
     * example3
     * Nested loop but inner loop runs only up to i.
     *
     * Running time: O(n^2)
     * 1 + 2 + 3 + ... + n = n(n+1)/2
     * Which simplifies to O(n^2).
     */
    public static void example3(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.println(i + " " + j);
            }
        }
    }

    /*
     * example4
     * Loop where i doubles each time.
     *
     * Running time: O(log n)
     * Each iteration multiplies i by 2.
     * Number of iterations is log2(n).
     */
    public static void example4(int n) {
        for (int i = 1; i < n; i *= 2) {
            System.out.println(i);
        }
    }

    /*
     * example5
     * Outer loop runs n times.
     * Inner loop halves k each time.
     *
     * Running time: O(n log n)
     * Outer loop runs n times.
     * Inner loop runs log n times.
     * Total = n * log n.
     */
    public static void example5(int n) {
        for (int i = 0; i < n; i++) {
            for (int k = n; k > 0; k /= 2) {
                System.out.println(i + " " + k);
            }
        }
    }
}