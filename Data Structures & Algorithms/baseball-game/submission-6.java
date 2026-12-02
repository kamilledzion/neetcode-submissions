class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> deque = new ArrayDeque<>();
        var sum = 0;

        for (String s : operations) {
            switch (s) {
                case "C" -> {
                    var removed = deque.pop();
                    sum = sum - removed;
                }
                case "+" -> {
                    var firstRemoved = deque.pop();
                    var secondRemoved = deque.pop();
                    var sumOfTwo = firstRemoved + secondRemoved;
                    deque.push(secondRemoved);
                    deque.push(firstRemoved);
                    deque.push(sumOfTwo);
                    sum = sum + sumOfTwo;
                }
                case "D" -> {
                    var removed = deque.pop();
                    var multiplication = removed * 2;
                    deque.push(removed);
                    deque.push(multiplication);
                    sum = sum + multiplication;
                }
                default -> {
                    int score = Integer.parseInt(s);
                    deque.push(score);
                    sum = sum + score;
                }
            }
        }

        return sum;
    }
}