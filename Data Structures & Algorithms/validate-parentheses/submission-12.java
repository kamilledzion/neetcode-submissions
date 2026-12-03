class Solution {
    // Justyna
    public boolean isValid(String s) {
        var map = Map.of('}', '{', ']', '[', ')', '(');
        Deque deque = new ArrayDeque<Character>();

        for (char c : s.toCharArray()) {
            var closing = map.get(c);
            if (closing != null) {
                if (deque.isEmpty()) {
                    return false;
                }
                var last = deque.pop();
                if (last != closing) {
                    return false;
                }
            } else {
                deque.push(c);
            }
        }

        return deque.isEmpty();
    }
}
