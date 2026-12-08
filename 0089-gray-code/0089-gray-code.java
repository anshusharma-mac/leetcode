class Solution {
    public List<Integer> grayCode(int n) {
        return new java.util.AbstractList<Integer>() {
            @Override
            public Integer get(int i) {
                return i ^ (i >> 1);
            }

            @Override
            public int size() {
                return 1 << n;
            }
        };
    }
}