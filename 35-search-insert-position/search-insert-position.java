class Solution {
    public int searchInsert(int[] nums, int target) {
        int idx = Arrays.binarySearch(nums, target);
        return idx < 0 ? -idx - 1 : idx;
    }
}