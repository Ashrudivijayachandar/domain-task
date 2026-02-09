class MissingNumber {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 4, 5 }; // missing number is 3
        int n = arr.length + 1;

        int totalSum = n * (n + 1) / 2;
        int arraySum = 0;

        for (int num : arr) {
            arraySum += num;
        }

        int missing = totalSum - arraySum;

        System.out.println("Missing number: " + missing);
    }
}
