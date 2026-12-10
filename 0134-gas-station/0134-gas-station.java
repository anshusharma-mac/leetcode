
// Already O(n), the optimal time; the 0ms shown by LeetCode also depends on its judge, so resubmit if it varies
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0, tank = 0, start = 0;
        int n = gas.length;

        for (int i = 0; i < n; ++i) {
            int diff = gas[i] - cost[i];
            total += diff;
            if ((tank += diff) < 0) {
                tank = 0;
                start = i + 1;
            }
        }

        return total >= 0 ? start : -1;
    }
}