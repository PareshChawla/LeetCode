class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        // Pair each car's position with its time to reach the target
        double[][] cars = new double[n][2];
        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = (double) (target - position[i]) / speed[i];
        }

        // Sort cars by starting position from closest to target to furthest
        Arrays.sort(cars, (a, b) -> Double.compare(b[0], a[0]));

        int fleets = 0;
        double maxTime = 0.0;

        for (double[] car : cars) {
            double time = car[1];
            // If this car takes longer than the fleet ahead, it cannot catch up
            if (time > maxTime) {
                fleets++;
                maxTime = time;
            }
        }

        return fleets;
    }
}
