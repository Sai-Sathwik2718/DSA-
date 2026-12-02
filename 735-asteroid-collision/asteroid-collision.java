class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stk = new Stack<>();
        for (int i = 0; i < asteroids.length; i++) {
            while (!stk.isEmpty() && stk.peek() > 0 && asteroids[i] < 0 && stk.peek() < -asteroids[i]) {
                stk.pop();
            } // <--- Close the while loop here

            if (!stk.isEmpty() && stk.peek() > 0 && asteroids[i] < 0) {
                if (stk.peek() == -asteroids[i]) {
                    stk.pop();
                }
            } else {
                stk.push(asteroids[i]);
            }
        }

        int[] ans = new int[stk.size()];
        for (int i = stk.size() - 1; i >= 0; i--) {
            ans[i] = stk.pop();
        }
        return ans;
    }
}