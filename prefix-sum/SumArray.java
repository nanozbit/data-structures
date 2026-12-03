
class SumArray {

  public static void main(String args[]) {
    int arr[] = { 2, 4, 1, 7, 3 };
    print(arr);

    int[] sumArray = buildPrefixSum(arr);
    print(sumArray);
    System.out.println(rangeSum(sumArray, 1, 3));
    System.out.println(rangeSum(sumArray, 0, 4));
  }

  static int[] buildPrefixSum(int[] nums) {

    int n = nums.length;
    int[] current = new int[n + 1];

    for (int i = 0; i < n; i++)
      current[i + 1] = current[i] + nums[i];

    return current;
  }

  static int rangeSum(int arr[], int left, int right) {
    if (left < 0 || right >= arr.length - 1 || left > right)
      throw new IllegalArgumentException("Range Invalid");
    return arr[right + 1] - arr[left];
  }

  static void print(int arr[]) {
    for (int i = 0; i < arr.length; i++)
      System.out.print(arr[i] + "->");

    System.out.print("nil");
    System.out.println();
  }
}
