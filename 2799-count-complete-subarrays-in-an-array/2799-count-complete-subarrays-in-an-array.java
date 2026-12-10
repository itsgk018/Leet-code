class Solution {
    public int countCompleteSubarrays(int[] nums) {
        
        int n = nums.length;

        // Count distinct elements in the whole array
        Map<Integer, Integer> totalMap = new HashMap<>();

        for (int num : nums) {
            totalMap.put(num, 1);
        }

        int distinct = totalMap.size();

        Map<Integer, Integer> window = new HashMap<>();
        int left = 0;
        int count = 0;

        for (int right = 0; right < n; right++) {
            window.put(nums[right],
                window.getOrDefault(nums[right], 0) + 1);

            while (window.size() == distinct) {
                // Every subarray starting at left and ending
                // at right or later is complete.
                count += n - right;

                int value = nums[left];
                window.put(value, window.get(value) - 1);

                if (window.get(value) == 0) {
                    window.remove(value);
                }

                left++;
            }
        }

        return count;
    }
}
