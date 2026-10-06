class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        if (k == 1) {
            return nums;
        }

        int[] ans = new int[nums.length - k + 1];
        int j = 0;

        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < nums.length; i++) {

            // Window ke bahar wale index ko remove karo
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Chhote elements ko remove karo
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                dq.pollLast();
            }

            dq.addLast(i);

            // Window complete hone ke baad answer store karo
            if (i >= k - 1) {
                ans[j++] = nums[dq.peekFirst()];
            }
        }

        return ans;
    }
}