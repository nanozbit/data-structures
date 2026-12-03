
class SumPairTarget {

  public static void main(String args[]) {
    int arr[] = { 10, 20, 25, 30, 40 };
    int target = 70;
    System.out.println(naiveMethod(arr, target));
    System.out.println(sol(arr,target));
  }

  static boolean naiveMethod(int arr[], int target) {
    boolean result = false;
    int n = arr.length;
    for (int i = 0; i < n; i++) {

      for (int j = i + 1; j < n; j++) {
        if (arr[i] + arr[j] == target)
          result = true;
      }
    }

    return result;
  }

  static boolean sol(int arr[], int target) {

    // Que valor debe tomar los arrays iniciales ?
    int left = 0, right = arr.length - 1;

    // Cual es mi condicion de salida
    while (left < right) {
      int sum = arr[left] + arr[right];

      if (sum == target)
        return true;
      else if (sum < target)
        left++;
      else
        right--;
    }

    return false;

  }
}
