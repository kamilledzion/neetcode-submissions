class MinStack {
    private final int[] stackArray;
    private int size = 0;
    private final int[] minArray;

    public MinStack() {
        stackArray = new int[30000];
        minArray = new int[30000];
    }

    public void push(int val) {
        stackArray[size] = val;

        if (size == 0) {
            minArray[size] = val;
        } else {
            minArray[size] = Math.min(minArray[size - 1], val);
        }

        size++;
    }

    public void pop() {
        size--;
    }

    public int top() {
        return stackArray[size - 1];
    }

    public int getMin() {
        return minArray[size - 1];
    }
}
