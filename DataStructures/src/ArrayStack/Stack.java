package ArrayStack;

public class Stack {
    int[] arr;
    int topOfStack;

    public Stack(int size) {
        arr = new int[size];
        topOfStack = -1;
        System.out.println("Stack created with size " + size);
    }

    public boolean isEmpty() {
        if(topOfStack == -1) {
            System.out.println("Stack is empty");
            return true;
        }
        else {
            return false;
        }
    }

    public boolean isFull() {
        if(topOfStack == arr.length - 1) {
            System.out.println("Stack is full");
            return true;
        }
        else {
            return false;
        }
    }

    public void push(int value) {
        if(isFull()) {
            System.out.println("Stack is full");
        }
        else {
            arr[topOfStack + 1] = value;
            topOfStack++;
        }
    }

    public int pop() {
        if(isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        else {
            int topOfStackValue = arr[topOfStack];
            topOfStack--;
            return topOfStackValue;
        }
    }

    public int peek() {
        if(isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        else {
            int topOfStackValue = arr[topOfStack];
            return topOfStackValue;
        }
    }

    public void delete() {
        arr = null;
        System.out.println("Stack is deleted");
    }
}
