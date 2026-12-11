class Solution {
    public int[] maxSlidingWindow(int[] signals, int k) {
        int n = signals.length;
        int[] ans = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>(); // stores indices

        for (int i = 0; i < n; i++) {
            // 1. Remove indices that have slid out of the left side of the window
            while (!dq.isEmpty() && dq.peekFirst() < i - k + 1) {
                dq.pollFirst();
            }

            // 2. Remove smaller elements from the back (they can never be the max)
            while (!dq.isEmpty() && signals[dq.peekLast()] < signals[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);

            // 3. Record the window maximum once the first k elements are processed
            if (i >= k - 1) {
                ans[i - k + 1] = signals[dq.peekFirst()];
            }
        }

        return ans;
    }
}