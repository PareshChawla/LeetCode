class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int best = 0;
        for(int x: nums) {
            set.add(x);
        }
        for(int x: set) {
            if(!set.contains(x - 1)) {
                int start = x;
                int length = 1;

                while(set.contains(start + 1)) {
                    start++;
                    length++;
                }
                best = Math.max(best, length);               
            }
        }
        return best;
    }
}