
/**
 * @author Wilson Zapata
 * @version 1.0.0
 */
class MaximunAverageSubarrayI {

  public static void main(String[] args) {
    int arr[] = { 5, 2, -1, 0, 3 };
    int k = 3;
    int n = arr.length;

    System.out.println(maxSumArray(arr, n, k));
  }

  static int maxSumArray(int arr[], int n, int k) {

    int sumMax = Integer.MIN_VALUE;

    for (int i = 0; i < n - k + 1; i++) {

      int currentSum = 0;

      for (int j = 0; j < k; j++)
        currentSum = currentSum + arr[i + j];

      sumMax = Math.max(currentSum, sumMax);
    }

    return sumMax;

  }
}
