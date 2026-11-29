class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        int[] arr = new int[2];

        for (int idx = 0; idx < nums.length; idx++) {
            Integer toSearch = target - nums[idx];

            if (hashMap.containsKey(toSearch)) {
                arr[0] = hashMap.get(toSearch);
                arr[1] = idx;
                return arr;
            }

            hashMap.put(nums[idx], idx);
        }

        return arr;
    }
}