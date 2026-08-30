import java.util.*;
public class TwoPointers {
public static boolean twoSum(int[] arr, int tar) {
    int low = 0,high = arr.length - 1;
    while (low < high) {
        int curr_sum = arr[low] + arr[high];
        if (curr_sum == tar) {
            return true;
        } else if (curr_sum < tar) {
            low++;
        } else {
            high--;
        }
    }
    return false;
}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Size of Array:");
    int n = sc.nextInt();
    int[] array = new int[n];
    System.out.println("Enter Elements into Array:");
    for (int i = 0; i < array.length; i++) {
        array[i] = sc.nextInt();
    }
    Arrays.sort(array);
    System.out.println("Entered Array:");
    for (int i = 0; i < array.length; i++) {
        System.out.print(array[i] + " ");
    }
    System.out.println("Enter Target:");
    int target = sc.nextInt();
    boolean found = twoSum(array, target);
    if (found) {
        System.out.println("Target sum " + target + " is found.");
    } else {
        System.out.println("Target sum " + target + " is not found.");
    }
}
}
