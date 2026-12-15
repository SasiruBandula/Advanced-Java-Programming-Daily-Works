interface Stack {
    public void push(int data);
    public void pop();
    public int size();
    public boolean isEmpty();
}

class StackImpl implements Stack {

    private int[] dataArray;

    StackImpl() {
        dataArray = new int[0];
    }

    @Override
    public void push(int data) {
        extendsArray();
        dataArray[dataArray.length - 1] = data;
    }

    private void extendsArray() {

        int[] tempDataArray = new int[dataArray.length + 1];

        for (int i = 0; i < dataArray.length; i++) {
            tempDataArray[i] = dataArray[i];
        }

        dataArray = tempDataArray;
    }

    @Override
    public void pop() {

        if (!isEmpty()) {

            int[] tempDataArray = new int[dataArray.length - 1];

            for (int i = 0; i < tempDataArray.length; i++) {
                tempDataArray[i] = dataArray[i];
            }

            dataArray = tempDataArray;
        }
    }

    @Override
    public boolean isEmpty() {
        return size() <= 0;
    }

    @Override
    public int size() {
        return dataArray.length;
    }

    @Override
    public String toString() {

        String list = "[";

        for (int i = 0; i < dataArray.length; i++) {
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

        s1.push(10);
        s1.push(20);
        s1.push(30);
        s1.push(40);
        s1.push(50);

        System.out.println(s1);

        System.out.println("Stack is empty    : " + s1.isEmpty());
        System.out.println("Size of the Stack : " + s1.size());

        System.out.println();

        s1.pop();

        System.out.println(s1);
    }
}