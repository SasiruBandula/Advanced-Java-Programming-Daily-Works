interface Stack {
    public void push(int data);
    public void pop();
    public int size();
    public int capacity();
    public boolean isEmpty();
}

class StackImpl implements Stack {

    private int[] dataArray;
    private int size;
    private int capacity;

    StackImpl() {
        dataArray = new int[0];
        size = 0;
        capacity = 0;
    }

    @Override
    public void push(int data) {

        if (size == capacity) {
            extendsArray();
        }

        dataArray[size] = data;
        size++;
    }

    private void extendsArray() {

        capacity = (capacity == 0) ? 1 : capacity * 2;

        int[] tempDataArray = new int[capacity];

        for (int i = 0; i < size; i++) {
            tempDataArray[i] = dataArray[i];
        }

        dataArray = tempDataArray;
    }

    @Override
    public void pop() {

        if (!isEmpty()) {
            size--;
        }
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public int capacity() {
        return capacity;
    }

    @Override
    public String toString() {

        String list = "[";

        for (int i = 0; i < size; i++) {
            list += dataArray[i] + ", ";
        }

        return isEmpty() ? "[empty]" : list + "\b\b]";
    }
}

class Demo {

    public static void main(String args[]) {

        Stack s1 = new StackImpl();

        System.out.println("Stack is empty    : " + s1.isEmpty());
        System.out.println("Size of the Stack : " + s1.size());
        System.out.println("Capacity          : " + s1.capacity());

        System.out.println();

        s1.push(10);
        s1.push(20);
        s1.push(30);
        s1.push(40);
        s1.push(50);

        System.out.println("Stack             : " + s1);
        System.out.println("Stack is empty    : " + s1.isEmpty());
        System.out.println("Size of the Stack : " + s1.size());
        System.out.println("Capacity          : " + s1.capacity());

        System.out.println();

        s1.pop();

        System.out.println("After POP");
        System.out.println("Stack             : " + s1);
        System.out.println("Size of the Stack : " + s1.size());
        System.out.println("Capacity          : " + s1.capacity());
    }
}