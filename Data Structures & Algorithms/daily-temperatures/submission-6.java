class Solution {
    // Justyna
    public int[] dailyTemperatures(int[] temperatures) {
        var ordered = new ArrayDeque<int[]>();

        for (int i = 0; i < temperatures.length; i++) {
            if (ordered.isEmpty() || temperatures[i] <= ordered.peek()[1]) {
                ordered.push(new int[] {i, temperatures[i]});
            } else {
                while (!ordered.isEmpty() && temperatures[i] > ordered.peek()[1]) {
                    temperatures[ordered.peek()[0]] = i - ordered.peek()[0];
                    ordered.pop();
                }

                ordered.push(new int[] {i, temperatures[i]});
            }
        }

        while (!ordered.isEmpty()) {
            var lastIndex = ordered.pop()[0];
            temperatures[lastIndex] = 0;
        }

        return temperatures;
    }
}
