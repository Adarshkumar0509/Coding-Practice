public class largest {

    public static void main(String[] args) {
        int[] arr = {3, 6, 5, 23, 9, 1};
        System.out.println(largest(arr));
    }

    static int largest(int[] arr) {
        int largest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }
        return largest;
    }
}
