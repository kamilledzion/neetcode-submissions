class Solution {
    public int calPoints(String[] operations) {
        var deque = new int[operations.length];
        var sum = 0;
        var index = 0;

        for (String s : operations) {
            switch (s) {
                case "C" -> {
                    sum = sum - deque[index - 1];
                    index--;
                }
                case "+" -> {
                    var sumOfTwo = deque[index - 1] + deque[index - 2];
                    deque[index] = sumOfTwo;
                    sum = sum + sumOfTwo;
                    index++;
                }
                case "D" -> {
                    var multiplication = deque[index - 1] * 2;
                    deque[index] = multiplication;
                    sum = sum + multiplication;
                    index++;
                }
                default -> {
                    int score = Integer.parseInt(s);
                    deque[index] = score;
                    sum = sum + score;
                    index++;
                }
            }
        }

        return sum;
    }
}