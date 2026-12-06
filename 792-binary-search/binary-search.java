class Solution {
    public int searchUtil(int[] nums, int target, int low, int high) {
        int mid = low + (high - low) / 2;

        if (low > high) {
            return -1;
        }
        else if (nums[mid] == target) {
            return mid;
        }
        else if (nums[mid] < target) {
            return searchUtil(nums, target, mid + 1, high);
        }
            
        return searchUtil(nums, target, low, mid - 1);
    }

    public int search(int[] nums, int target) {
        return searchUtil(nums, target, 0, nums.length - 1);
    }
}