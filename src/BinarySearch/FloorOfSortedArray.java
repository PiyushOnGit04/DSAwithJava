package BinarySearch;

public class FloorOfSortedArray {
    public static void main(String[] args) {
        int[] nums = {1, 2, 4, 5, 6, 10, 12};
        int target = 10;
        System.out.println(floor(nums, target)); // Output: 2 (nums[2] = 4)
    }

    public static int floor(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;
        int ans = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                return mid; // Exact match is the floor
            } else if (nums[mid] < target) {
                ans = mid; // Potential floor
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return ans; // Index of floor element, or -1 if none exists
    }
}