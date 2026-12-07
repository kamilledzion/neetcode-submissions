class MinStack {
    private final Deque<Integer> stackArray;
    private final Deque<Integer> minStack;

    public MinStack() {
        stackArray = new ArrayDeque<>();
        minStack = new ArrayDeque<>();
    }

    public void push(int val) {
        stackArray.push(val);

        if (minStack.isEmpty()) {
            minStack.push(val);
        } else {
            minStack.push(Math.min(minStack.peek(), val));
        }
    }

    public void pop() {
        stackArray.pop();
        minStack.pop();
    }

    public int top() {
        return stackArray.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}
