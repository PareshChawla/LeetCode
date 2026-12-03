import java.util.*;

class Solution {
    public int subarraysDivByK(
        int[] nums, int k) {

        Map<Integer, Integer> map =
            new HashMap<>();

        map.put(0, 1);

        int prefixSum = 0;
        int answer = 0;

        for (int num : nums) {

            prefixSum += num;

            int remainder = prefixSum % k;

            if (remainder < 0) {
                remainder += k;
            }

            answer += map.getOrDefault(
                remainder, 0
            );

            map.put(
                remainder,
                map.getOrDefault(remainder, 0)
                    + 1
            );
        }

        return answer;
    }
}