package SinglyLinkedList;

public class SinglyLinkedList {
    public int size;
    public Node head;
    public Node tail;

    public Node CreateSinglyLinkedList(int value) {
        Node node = new Node();
        node.value = value;
        node.next = null;

        size = 1;
        head = node;
        tail = node;

        return head;
    }

    public void Insert(int value, int location){
        Node node = new Node();
        node.value = value;

        if(head == null) {
            CreateSinglyLinkedList(value);
            return;
        }
        else if(location == 0) {
            node.next = head;
            head = node;
        }
        else if(location >= size) {
            tail.next = node;
            node.next = null;
            tail = node;
        }
        else {
            Node tempNode = head;
            int index = 0;
            while(index < location - 1) {
                tempNode = tempNode.next;
                index++;
            }
            Node nextNode = tempNode.next;
            tempNode.next = node;
            node.next = nextNode;
        }
        size++;
    }

    public void Traverse() {
        if(head == null) {
            System.out.println("Linked list is empty");
        }
        else {
            Node tempNode = head;
            while(tempNode.next != null) {
                System.out.print(tempNode.value);
                System.out.print(" -> ");
                tempNode = tempNode.next;
            }
            System.out.print(tempNode.value);
            System.out.println();
        }
    }

    public boolean Search(int nodeValue) {
        if(head == null) {
            System.out.println("Element not found");
            return false;
        }
        else {
            Node tempNode = head;
            for (int index = 0; index < size; index++) {
                if(tempNode.value == nodeValue) {
                    System.out.println("Element found at index - " + index);
                    return true;
                }
                tempNode = tempNode.next;
            }
        }
        System.out.println("Element not found");
        return false;
    }

    public void Delete(int location) {
        if(head == null) {
            System.out.println("Linkedlist is empty");
            return;
        }
        else if(location == 0) {
            if(size == 1) {
                head = null;
                tail = null;
                System.out.println("Only one element available and it's deleted");
            }
            else {
                head = head.next;
                System.out.println("Element deleted at index " + location);
            }
            size--;
        }
        else if (location >= size - 1) {
            Node beforeLastNode = head;
            for (int index = 0; index < size - 2; index++) {
                beforeLastNode = beforeLastNode.next;
            }
            beforeLastNode.next = null;
            tail = beforeLastNode;
        }
        else {
            Node currentNode = head;
            Node newNext = currentNode.next.next;
            for (int index = 0; index < location - 1; index++) {
                currentNode = currentNode.next;
                newNext = currentNode.next.next;
            }
            currentNode.next = newNext;
            size--;
            System.out.println("Element deleted at location - " + location);
        }
    }

    public void deleteSLL() {
        if(head == null) {
            System.out.println("Linked list is already empty");
        }
        else {
            Node currentNode = head;
            head = null;

            for (int index = 0; index < size - 1; index++) {
                Node nextNode = currentNode.next;
                currentNode.next = null;
                currentNode = nextNode;
            }

            tail = null;
            size = 0;
        }
    }

//    Implement the following on the SinglyLinkedList class:
//    push
//    This function should take in a value and add o node to the end of the SinglyLinkedList.
    public void Push(int nodeValue) {
        if(head == null) {
            CreateSinglyLinkedList(nodeValue);
        }
        else {
            Node newTail = new Node();
            newTail.value = nodeValue;
            newTail.next = null;

            tail.next = newTail;
            tail = newTail;

            size++;

            System.out.println("Element added to tail");
        }
    }

//    Implement the following on the SinglyLinkedList class:pop
//    This function should remove a node at the end of the SinglyLinkedList. It should return the node removed.
    public Node Pop() {
        if(head == null) {
            System.out.println("Singly linked list is empty");
            return null;
        }
        else if(size == 1) {
            Node removedNode = head;
            head = null;
            tail = null;
            size--;
            System.out.println("Element removed at head");
            return removedNode;
        }
        else {
            Node currentNode = head;
            for(int index = 1; index < size - 1; index++) {
                currentNode = currentNode.next;
            }
            Node removedNode =  currentNode.next;
            currentNode.next = null;
            tail = currentNode;
            size--;
            System.out.println("Element removed from tail");
            return removedNode;
        }
    }

//    Insert
//    This function should insert a node at a specified index in a  SinglyLinkedList.
//    It should return true if the index is valid, and false if the index is invalid
//            (less than 0 or greater the length of the list).
    public boolean insert(int nodeValue, int index) {
        Node node = new Node();
        node.value = nodeValue;
        if(index >= size || index < 0) {
            System.out.println("False");
            return false;
        }
        else if (index == 0) {
            node.next = head;
            head = node;

            if(size == 0) {
                tail = node;
            }
            size++;
            System.out.println("True");
            return true;
        }
        else if (index == size - 1) {
            node.next = null;
            tail.next = node;
            tail = node;
            size++;
            System.out.println("True");
            return true;
        }
        else {
            Node currentNode = head;
            Node beforeNode = new Node(), nextNode = new Node();
            for(int i = 0; i < index; i++) {
                beforeNode = currentNode;
                nextNode = currentNode.next;
                currentNode = currentNode.next;
            }
            beforeNode.next = node;
            node.next = nextNode;
            size++;
            System.out.println("True");
            return true;
        }
    }

//    This function should find a node at a specified index in a  SinglyLinkedList.
//    It should return the found node.
    public Node get(int index) {
        if(head == null) {
            System.out.println("Linked list is empty");
            return new Node();
        }
        else if(index == 0) {
            return head;
        }
        else if(index >= size) {
            System.out.println("Index out of bound");
            return new Node();
        }
        else if (index == size - 1){
            return tail;
        }
        else {
            Node currentNode = head;

            for(int i = 0; i < index; i++) {
                currentNode = currentNode.next;
            }
            return currentNode;
        }
    }

//    Rotate
//    This function should rotate all the nodes in the list by some number passed in.
//    For instance, if your list looks like 1 -> 2 -> 3 -> 4 -> 5 and you rotate by 2,
//    the list should be modified to 3 -> 4 -> 5 -> 1 -> 2. The number passed in  to rotate can be any integer.
//    Time Complexity : O(N), where N is the length of the list.
//    Space Complexity : O(1)

    //Rotate
    public String rotate(int number) {
        if(size == 0) {
            System.out.println("Linked list is empty. Nothing to rotate");
            return null;
        }
        else if(number <= 0 || number > size) {
            System.out.println("Number provided to rotate is out of bound");
            return null;
        }
        else {
            Node currentNode = head;

            for(int index = 0; index < number; index++) {
                tail.next = currentNode;
                tail = currentNode;
                currentNode = currentNode.next;
                tail.next = null;
            }
            head = currentNode;
            System.out.println("Linked list rotated");
            return "Success";
        }
    }

//    Set
//    This function should accept an index and a value and update the value of the node
//    in the SinglyLinkedList at the index with new value. It should return true if the node is updated
//    successfully or false if an invalid index is passed in.
    public boolean Set(int index, int value) {
        if(index < 0 || index >= size) {
            System.out.println("Index out of bound");
            return false;
        }
        else {
            Node currentNode = head;
            for(int i = 0; i < index; i++) {
                currentNode = currentNode.next;
            }
            currentNode.value = value;
            return true;
        }
    }

//    Singly Linked List - Remove
//    Implement a function on the SinglyLinkedList class which should remove a node at a
//    specified index in a SinglyLinkedList. If the index is valid it should return the
//    removed node otherwise it should return null.
    public Node Remove(int index) {
        if(index < 0 || index >= size){
            System.out.println("Element out of bound");
            return null;
        }
        else if(index == 0) {
            Node removedNode = head;
            if(size == 1) {
                head = tail = null;
            }
            else {
                Node newHead = head.next;
                head.next = null;
                head = newHead;
            }

            size--;
            return removedNode;
        }
        else {
            Node currentNode = head;
            Node previousNode = new Node();
            for(int i = 0; i < index; i++) {
                previousNode = currentNode;
                currentNode = currentNode.next;
            }

            if(index == size - 1) {
                previousNode.next = null;
                tail = previousNode;
            }
            else {
                previousNode.next = currentNode.next;
                currentNode.next = null;
            }
            size--;
            return currentNode;
        }
    }
}
