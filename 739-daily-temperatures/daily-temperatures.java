class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> stack = new ArrayDeque<>();
        int n = temperatures.length;
        int[] result = new int[n];
        for(int i = 0; i < n; i++) {
            int currentIndex = i;
            while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prev = stack.pop();               
                int workingDays = currentIndex - prev;
                result[prev] = workingDays;
            }
            stack.push(i);           
        }
        return result;
    }
}