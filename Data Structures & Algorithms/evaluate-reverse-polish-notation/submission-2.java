class Solution {
    public int evalRPN(String[] tokens) {
        var operators = Set.of("+", "-", "*", "/");
        var subResults = new ArrayDeque<Integer>();

        for (String s : tokens) {
            if (!operators.contains(s)) {
                subResults.push(Integer.parseInt(s));
            } else {
                var first = subResults.pop();
                var second = subResults.pop();
                Integer subResult = switch (s) {
                    case "+" -> first + second;
                    case "-" -> second - first;
                    case "*" -> first* second;
                    case "/" -> second / first;
                    default -> throw new IllegalArgumentException("Not supported operation");
                };

                subResults.push(subResult);
            }
        }

        return subResults.peek();
    }
}
