class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        var ordered = new ArrayDeque<Integer>();

        for (int i = 0; i < temperatures.length; i++) {
            if (ordered.isEmpty()) {
                ordered.push(i);
            } else {
                var lastIndex = ordered.peek();
                if (temperatures[i] <= temperatures[lastIndex]) {
                    ordered.push(i);
                    continue;
                }

                while (temperatures[i] > temperatures[lastIndex]) {
                    temperatures[lastIndex] = i - lastIndex;
                    ordered.pop();
                    if (ordered.isEmpty()) {
                        break;
                    }

                    lastIndex = ordered.peek();
                }

                ordered.push(i);
            }
        }

        while (!ordered.isEmpty()) {
            var lastIndex = ordered.pop();
            temperatures[lastIndex] = 0;
        }

        return temperatures;
    }
}
