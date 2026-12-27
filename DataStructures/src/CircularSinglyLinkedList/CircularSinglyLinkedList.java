package CircularSinglyLinkedList;

public class CircularSinglyLinkedList {
    Node head;
    Node tail;
    int size;

    public Node Create(int value) {
        Node node = new Node();
        node.value = value;
        node.next = node;
        head = node;
        tail = node;
        size++;
        return node;
    }

    public void Insert(int nodeValue, int index) {
        Node node = new Node();
        node.value = nodeValue;

        if(head == null) {
            System.out.println("Element added to the empty list");
            Create(nodeValue);
        }
        else if(index == 0) {
            node.next = head;
            head = node;
            System.out.println("Element inserted at head");
            size++;
        }
        else if(index >= size) {
            tail.next = node;
            tail = node;
            System.out.println("Element inserted at tail");
            size++;
        }
        else {
            Node currentNode = head;
            Node previousNode = new Node();
            for(int i = 0; i < index; i++) {
                previousNode = currentNode;
                currentNode = currentNode.next;
            }
            previousNode.next = node;
            node.next = currentNode;
            System.out.println("Element inserted at index - " + index);
            size++;
        }
        tail.next = head;
    }

    public void Traverse() {
        if(head == null) {
            System.out.println("List is empty");
        }
        else if(size == 1) {
            System.out.println(head.value);
        }
        else {
            Node currentNode = head;
            for(int index = 0; index < size - 1; index++) {
                System.out.print(currentNode.value + "->");
                currentNode = currentNode.next;
            }
            System.out.print(currentNode.value);
        }
    }

    public boolean Search(int nodeValue) {
        if(head == null) {
            System.out.println("List is empty");
            return false;
        }
        else {
            Node currentNode = head;

            for(int index = 0; index < size; index++) {
                if(currentNode.value == nodeValue) {
                    System.out.println("Element found at index - " + index);
                    return true;
                }
                currentNode = currentNode.next;
            }
        }
        System.out.println("Element not found in the list");
        return false;
    }

    public void Delete(int index) {
        if(head == null) {
            System.out.println("List is empty");
        }
        else if(index < 0 || index >= size) {
            System.out.println("Index out of bound");
        }
        else if(index == 0) {
            if(size == 1) {
                head = tail = null;
                size = 0;
            }
            else {
                Node newHead = head.next;
                head.next = null;
                head = newHead;
                tail.next = head;
                size--;
            }
        }
        else {
            Node currentNode = head;
            Node previousNode = new Node();

            for(int i = 0; i < index; i++) {
                previousNode = currentNode;
                currentNode = currentNode.next;
            }

            if(index == size - 1) {
                previousNode.next = head;
                tail = previousNode;
                currentNode.next = null;
            }
            else {
                Node newNext = currentNode.next;
                previousNode.next = newNext;
                currentNode.next = null;
            }
            size--;
        }
    }

    public void DeleteCSLL() {
        if(head == null) {
            System.out.println("List is empty");
        }
        else if(size == 1){
            head.next = null;
            head = tail = null;
        }
        else {
            Node currentNode = head;
            for(int index = 0;index < size; index++) {
                Node newNode = currentNode;
                currentNode = currentNode.next;
                newNode.next = null;
            }
            tail.next = null;
            head = tail = null;
        }
        size = 0;
    }

    public void prepend(int value) {
        Node headNode = new Node();
        headNode.value = value;

        if(head == null) {
            headNode.next = headNode;
            head = tail = headNode;
        }
        else {
            headNode.next = head;
            head = headNode;
        }
        size++;
        System.out.println("Element inserted at head");
    }

    public void append(int value) {
        Node newTail = new Node();
        newTail.value = value;

        if(head == null) {
            newTail.next = newTail;
            head = tail = newTail;
        }
        else {
            tail.next = newTail;
            newTail.next = head;
            tail = newTail;
        }
        size++;
        System.out.println("Element inserted at tail");
    }

    public boolean DeleteByValue(int value) {
        Node currentNode = head;
        Node previousNode = new Node();
        if(head == null) {
            System.out.println("List is empty");
            return false;
        }
        else if(size == 1) {
            currentNode.next = null;
            head = tail = null;
            size--;
            return true;
        }
        else if(head.value == value) {
            head = currentNode.next;
            currentNode.next = null;
            tail.next = head;
            size--;
            return true;
        }
        else {
            for (int index = 0; index < size - 1; index++) {
                if(currentNode.value == value) {
                    previousNode.next = currentNode.next;
                    size--;
                    return true;
                }
                previousNode = currentNode;
                currentNode = currentNode.next;
            }
            if(currentNode.value == value) {
                previousNode.next = head;
                tail = previousNode;
                currentNode.next = null;
                size--;
                return true;
            }
            System.out.println("Value provided doesn't exist in list");
            return false;
        }
    }

    public int countNodes() {
        return size;
    }

    @Override
    public String toString() {
        if(size == 0) {
            return "List is empty";
        }
        else {
            StringBuilder sb = new StringBuilder();
            Node currentNode = head;

            for (int index = 0; index < size; index++) {
                sb.append(currentNode.value);
                if(index != size - 1) {
                    sb.append(" -> ");
                }
                currentNode = currentNode.next;
            }
            return sb.toString();
        }
    }
}
