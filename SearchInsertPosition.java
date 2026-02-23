

public class SearchInsertPosition {
    public static int searchInsert(int[] nums, int target) {
        int n = nums.length;
        int low = 0, high = n - 1;
        int ans = n;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] >= target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        // Example 1: nums = [1,3,5,6], target = 5 → 2
        int[] nums1 = {1, 3, 5, 6};
        System.out.println(searchInsert(nums1, 5));  // Output: 2

        // Example 2: nums = [1,3,5,6], target = 2 → 1
        System.out.println(searchInsert(nums1, 2));  // Output: 1

        // Example 3: nums = [1,3,5,6], target = 7 → 4
        System.out.println(searchInsert(nums1, 7));  // Output: 4
    }
}
