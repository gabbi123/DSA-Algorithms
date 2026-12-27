package DoublyLinkedList;

public class DoublyLinkedList {
    int size;
    Node head;
    Node tail;

    public Node Create(int nodeValue) {
        Node node = new Node();
        node.value = nodeValue;
        node.next = null;
        node.previous = null;
        head = tail = node;
        size++;
        System.out.println("Doubly linked list created");
        return node;
    }

    public void Insert(int nodeValue, int location) {
        Node node = new Node();
        node.value = nodeValue;

        if(head == null) {
            Create(nodeValue);
        }
        else if(location == 0) {
            node.next = head;
            head.previous = node;
            head = node;
            size++;
        }
        else if(location >= size) {
            node.previous = tail;
            node.next = null;
            tail.next = node;
            tail = node;
            size++;
        }
        else {
            Node currentNode = head;
            for(int index = 0; index < location; index++) {
                currentNode = currentNode.next;
            }
            node.previous = currentNode.previous;
            node.next = currentNode;
            currentNode.previous.next = node;
            currentNode.previous = node;
            size++;
        }
    }

    public void Traverse() {
        if(head == null) {
            System.out.println("List is empty");
        }
        else {
            Node currentNode = head;

            for(int index = 0; index < size - 1; index++) {
                System.out.print(currentNode.value);
                System.out.print(" -> ");
                currentNode = currentNode.next;
            }
            System.out.print(currentNode.value);
        }
    }

    public void ReverseTraverse() {
        if(head == null) {
            System.out.println("List is empty");
        }
        else {
            Node currentNode = tail;
            for(int index = 0; index < size - 1; index++) {
                System.out.print(currentNode.value);
                System.out.print(" <- ");
                currentNode = currentNode.previous;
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
            System.out.println("Element not found");
            return false;
        }
    }

    public void Delete(int location) {
        if(head == null) {
            System.out.println("List is empty");
        }
        else if(location < 0 && location >= size) {
            System.out.println("Index out of bound");
        }
        else if(location == 0) {
            if(size == 1) {
                head = tail = null;
                size = 0;
            }
            else {
                Node newHead = head.next;
                head.next = null;
                newHead.previous = null;
                head = newHead;
                size--;
            }
        }
        else if(location == size - 1) {
            Node newTail = tail.previous;
            tail.previous = null;
            newTail.next = null;
            tail = newTail;
            size--;
        }
        else {
            Node currentNode = head;
            for(int index = 0; index < location; index++) {
                currentNode = currentNode.next;
            }
            currentNode.previous.next = currentNode.next;
            currentNode.next.previous = currentNode.previous;
            currentNode.next = currentNode.previous = null;
            size--;
        }
    }

    public void DeleteDLL() {
        if(head == null) {
            System.out.println("List is already empty");
        }
        else {
            Node currentNode = head;

            for(int index = 0; index < size; index++) {
                Node dnode = currentNode;
                currentNode = currentNode.next;
                dnode.previous = dnode.next = null;
            }
            head = tail = null;
            size = 0;
        }
    }
}
