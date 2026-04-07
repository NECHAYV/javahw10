public class Main {
    public static void main(String[] args) {
        int[] inputArray1 = {10000, 3500, 5000, 12000, 8000};
        int sum = 0, min = inputArray1[0], max = inputArray1[0];
        for (int payment : inputArray1) {
            sum += payment;
            if (payment > max) max = payment;
            if (payment < min) min = payment;
        }
        float average = (float) sum / inputArray1.length;
        float[] outputArray1 = {sum, max, min, average};
        System.out.println("inputArray1: " + java.util.Arrays.toString(inputArray1));
        System.out.println("outputArray1: " + java.util.Arrays.toString(outputArray1));

        int[] inputArray2 = {42000, 50000, 39000, 144000, 33000};
        float[] outputArray2 = new float[inputArray2.length];
        for (int i = 0; i < inputArray2.length; i++) {
            outputArray2[i] = inputArray2[i] * 0.13f;
        }
        System.out.println("inputArray2: " + java.util.Arrays.toString(inputArray2));
        System.out.println("outputArray2: " + java.util.Arrays.toString(outputArray2));

        int[] inputArray3 = {4000, 6000, 8000, 2000, 20000};
        boolean[] outputArray3 = new boolean[inputArray3.length];
        for (int i = 0; i < inputArray3.length; i++) {
            outputArray3[i] = inputArray3[i] > 5000;
        }
        System.out.println("inputArray3: " + java.util.Arrays.toString(inputArray3));
        System.out.println("outputArray3: " + java.util.Arrays.toString(outputArray3));

        int[] inputArray4 = {25000, 24000, -100, 20000, 18000};
        boolean outputArray4 = true;
        for (int checking : inputArray4) {
            if (checking < 0) {
                outputArray4 = false;
                break;
            }
        }
        System.out.println("inputArray4: " + java.util.Arrays.toString(inputArray4));
        System.out.println("outputArray4: " + outputArray4);

        int[] inputArray5 = {20000, -5000, 15000, 0, 8000};
        int profitableMonths = 0;
        for (int profit : inputArray5) {
            if (profit > 0) {
                profitableMonths++;
            }
        }
        int outputArray5 = profitableMonths;
        System.out.println("inputArray5: " + java.util.Arrays.toString(inputArray5));
        System.out.println("outputArray5: " + outputArray5);
    }
}
