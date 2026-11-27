class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (count.containsKey(nums[i])) {
                count.put(nums[i], count.get(nums[i]) + 1);
            } else {
                count.put(nums[i], 1);
            }
        }

        List<List<Integer>> bucket = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++) {
            bucket.add(new ArrayList<>());
        }

        for (int i: count.keySet()) {
            int freq = count.get(i);
            bucket.get(freq).add(i);
        }

        int[] out = new int[k];
        int num = 0;

        for (int i = bucket.size() - 1; i >=0; i--) {
            for (int j : bucket.get(i)) {
                out[num] = j;
                num++;

                if (num == k) {
                    return out;
                }
            }
        }
        return out;
    }
}
