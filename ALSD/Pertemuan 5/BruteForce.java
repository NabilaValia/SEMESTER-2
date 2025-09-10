public class BruteForce {
    public static void main(String[] args) {
        int[] data = {12, 22, 45, 67, 96, 3, 8, 50};
        int maks = data[0];
        int min = data[0];

        for (int i = 1; i < data.length; i++) {
            if (data[i] > maks) {
                maks = data[i];
            }
            if (data[i] < min) {
                min = data[i];
            }
        }

        System.out.println("Nilai Maksimum (Brute Force): " + maks);
        System.out.println("Nilai Minimum (Brute Force): " + min);
    }
}
