class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] output = new int[2];

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                output[1] = i;
                output[0] = map.get(complement);
                return output;
            }

            map.put(nums[i], i);
        }

        return output;
    }
}
