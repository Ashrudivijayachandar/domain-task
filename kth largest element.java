import java.util.Arrays;

class KthLargest {
    public static void main(String[] args) {
        int[] arr = { 7, 10, 4, 3, 20, 15 };
        int k = 3;

        Arrays.sort(arr);

        int kthLargest = arr[arr.length - k];

        System.out.println("Kth largest element: " + kthLargest);
    }
}
