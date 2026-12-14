class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        var fleets = 0;
        int[][] carsOrdered = new int[position.length][2];
        var lastTime = -1.0;
        var fleetStarted = false;

        for (int i = 0; i < position.length; i++) {
            carsOrdered[i] = new int[] {position[i], speed[i]};
        }

        Arrays.sort(carsOrdered, (a, b) -> Integer.compare(b[0], a[0]));

        for (int[] car : carsOrdered) {
            double timeToTarget = (double) (target - car[0]) / car[1];

            if (lastTime < 0) {
                lastTime = timeToTarget;
                fleetStarted = true;
            } else {
                if (timeToTarget > lastTime) {
                    fleets++;
                    lastTime = timeToTarget;
                }
            }
        }

        return fleets + (fleetStarted ? 1 : 0);
    }
}
