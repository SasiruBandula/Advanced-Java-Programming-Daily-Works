interface Stack {
    public void push(int data);
    public void pop();
    public int peek();
    public int poll();
    public int search(int data);
    public int size();
    public int capacity();
    public void clear();
    public int[] toArray();
    public boolean isEmpty();
    public void trimToSize();
}

class StackImpl implements Stack {

    private int[] dataArray;
    private int nextIndex;
    private int initCapacity;
    private double loadFact;

    StackImpl(int initCapacity, double loadFact) {

        dataArray = new int[initCapacity];

        this.initCapacity = initCapacity;
        this.loadFact = loadFact;

        nextIndex = 0;
    }

    @Override
    public void push(int data) {

        if (isFull()) {
            extendsArray();
        }

        dataArray[nextIndex++] = data;
    }

    private boolean isFull() {
        return nextIndex >= dataArray.length;
    }

    private void extendsArray() {

        int newCapacity = (int) (dataArray.length * (1 + loadFact));

        if (newCapacity <= dataArray.length) {
            newCapacity = dataArray.length + 1;
        }

        int[] tempDataArray = new int[newCapacity];

        for (int i = 0; i < dataArray.length; i++) {
            tempDataArray[i] = dataArray[i];
        }

        dataArray = tempDataArray;
    }

    @Override
    public void pop() {

        if (!isEmpty()) {
            dataArray[--nextIndex] = 0;
        }
    }

    @Override
    public boolean isEmpty() {
        return size() <= 0;
    }

    @Override
    public int size() {
        return nextIndex;
    }

    @Override
    public int capacity() {
        return dataArray.length;
    }

    @Override
    public String toString() {

        String list = "[";

        for (int i = nextIndex - 1; i >= 0; i--) {
            list += dataArray[i] + ", ";
        }

        return isEmpty() ? "[empty]" : list + "\b\b]";
    }

    @Override
    public int peek() {

        return isEmpty() ? -1 : dataArray[nextIndex - 1];
    }

    @Override
    public int poll() {

        if (isEmpty()) {
            return -1;
        }

        int topData = dataArray[nextIndex - 1];

        pop();

        return topData;
    }

    @Override
    public int search(int data) {

        for (int i = 0; i < nextIndex; i++) {

            if (dataArray[i] == data) {
                return (nextIndex - 1) - i;
            }
        }

        return -1;
    }

    @Override
    public void clear() {

        dataArray = new int[initCapacity];

        nextIndex = 0;
    }

    @Override
    public int[] toArray() {

        int[] tempDataArray = new int[size()];

        for (int i = 0; i < nextIndex; i++) {

            tempDataArray[i] = dataArray[(nextIndex - 1) - i];
        }

        return tempDataArray;
    }

    @Override
    public void trimToSize() {

        int[] tempDataArray = new int[nextIndex];

        for (int i = 0; i < nextIndex; i++) {
            tempDataArray[i] = dataArray[i];
        }

        dataArray = tempDataArray;
    }
}

class Demo {

    public static void main(String args[]) {

        Stack s1 = new StackImpl(10, 0.5);

        System.out.println("Capacity : " + s1.capacity());
        System.out.println("Size     : " + s1.size());

        s1.push(10);
        s1.push(20);
        s1.push(30);
        s1.push(40);
        s1.push(50);
        s1.push(60);
        s1.push(70);
        s1.push(80);
        s1.push(90);
        s1.push(100);

        System.out.println();
        System.out.println("Stack    : " + s1);
        System.out.println("Capacity : " + s1.capacity());
        System.out.println("Size     : " + s1.size());

        System.out.println();

        s1.push(110);

        System.out.println("After PUSH");
        System.out.println("Stack    : " + s1);
        System.out.println("Capacity : " + s1.capacity());
        System.out.println("Size     : " + s1.size());

        System.out.println();

        s1.pop();
        s1.pop();
        s1.pop();

        System.out.println("After POP");
        System.out.println("Stack    : " + s1);
        System.out.println("Capacity : " + s1.capacity());
        System.out.println("Size     : " + s1.size());

        System.out.println();

        System.out.println("PEEK     : " + s1.peek());
        System.out.println("POLL     : " + s1.poll());

        System.out.println();

        System.out.println("SEARCH 50 : " + s1.search(50));

        System.out.println();

        System.out.println("TO ARRAY");

        int[] arr = s1.toArray();

        System.out.print("[");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);

            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");

        System.out.println();

        s1.trimToSize();

        System.out.println("After TRIM TO SIZE");
        System.out.println("Stack    : " + s1);
        System.out.println("Capacity : " + s1.capacity());
        System.out.println("Size     : " + s1.size());

        System.out.println();

        s1.clear();

        System.out.println("After CLEAR");
        System.out.println("Stack    : " + s1);
        System.out.println("Capacity : " + s1.capacity());
        System.out.println("Size     : " + s1.size());
        System.out.println("Is Empty : " + s1.isEmpty());
    }
}