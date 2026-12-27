class Solution {
public:
    int maximumGap(vector<int>& nums) {
        int n = nums.size();
        if (n < 2) return 0;

        int mn = *min_element(nums.begin(), nums.end());
        int mx = *max_element(nums.begin(), nums.end());
        if (mn == mx) return 0;

        int size = max(1, (mx - mn) / (n - 1));
        int count = (mx - mn) / size + 1;

        vector<int> lo(count, INT_MAX), hi(count, INT_MIN);

        for (int x : nums) {
            int i = (x - mn) / size;
            lo[i] = min(lo[i], x);
            hi[i] = max(hi[i], x);
        }

        int ans = 0, prev = mn;
        for (int i = 0; i < count; i++) {
            if (lo[i] == INT_MAX) continue;
            ans = max(ans, lo[i] - prev);
            prev = hi[i];
        }

        return ans;
    }
};