public class DivideConquer {

    public static int[] cariMaksMin(int[] data, int low, int high) {
        int[] result = new int[2]; // index 0: maks, index 1: min

        if (low == high) { // satu elemen
            result[0] = data[low];
            result[1] = data[low];
        } else if (high == low + 1) { // dua elemen
            if (data[low] > data[high]) {
                result[0] = data[low];
                result[1] = data[high];
            } else {
                result[0] = data[high];
                result[1] = data[low];
            }
        } else {
            int mid = (low + high) / 2;
            int[] left = cariMaksMin(data, low, mid);
            int[] right = cariMaksMin(data, mid + 1, high);

            result[0] = Math.max(left[0], right[0]); // max
            result[1] = Math.min(left[1], right[1]); // min
        }

        return result;
    }
    public static void main(String[] args) {
        int[] data = {12, 22, 45, 67, 96, 3, 8, 50};
        int[] hasil = cariMaksMin(data, 0, data.length - 1);
        System.out.println("Nilai Maksimum (Divide and Conquer): " + hasil[0]);
        System.out.println("Nilai Minimum (Divide and Conquer): " + hasil[1]);
    }
}
