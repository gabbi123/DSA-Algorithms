package CircularDoublyLinkedList;

public class CircularDoublyLinkedList {
    int size = 0;
    Node head;
    Node tail;

    public Node Create(int nodeValue) {
        Node node = new Node();
        node.next = node;
        node.previous = node;
        node.value = nodeValue;
        head = tail = node;
        size = 1;
        System.out.println("Doubly linked list created");
        return head;
    }

    public void Insert(int nodeValue, int location) {
        Node node = new Node();
        node.value = nodeValue;

        if(head == null) {
            Create(nodeValue);
        }
        else if(location < 0) {
            System.out.println("Index out of bound");
        }
        else if(location == 0) {
            node.next = head;
            node.previous = tail;
            head.previous = node;
            tail.next = node;
            head = node;
            size++;
        }
        else if(location >= size) {
            node.previous = tail;
            node.next = head;
            head.previous = node;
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

            for(int index = 0; index < size; index++) {
                System.out.print(currentNode.value);
                if(index != size - 1) {
                    System.out.print(" -> ");
                }
                currentNode = currentNode.next;
            }
        }
    }

    public void ReverseTraversal() {
        if(head == null) {
            System.out.println("List is empty");
        }
        else {
            Node currentNode = tail;
            for(int index = 0; index < size; index++) {
                System.out.print(currentNode.value);
                if(index != size - 1) {
                    System.out.print(" <- ");
                }
                currentNode = currentNode.previous;
            }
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
        else if(location < 0 || location >= size) {
            System.out.println("Index out of bound");
        }
        else if(location == 0) {
            if(size == 1) {
                head.next = head.previous = null;
                head = tail = null;
                size = 0;
            }
            else {
                Node newHead = head.next;
                newHead.previous = tail;
                head.next = head.previous = null;
                head = newHead;
                tail.next = newHead;
                size--;
            }
        }
        else if(location == size - 1){
            Node newTail = tail.previous;
            newTail.next = head;
            head.previous = newTail;
            tail.previous = tail.next = null;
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

    public void DeleteCDLL() {
        if(head == null) {
            System.out.println("List is already empty");
        }
        else {
            Node currentNode = head;
            for(int index = 0; index < size; index++) {
                Node toDelete = currentNode;
                currentNode = currentNode.next;
                toDelete.next = toDelete.previous = null;
            }
            head = tail = null;
            size = 0;
        }
    }
}
