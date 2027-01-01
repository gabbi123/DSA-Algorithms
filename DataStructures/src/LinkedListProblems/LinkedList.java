package LinkedListProblems;

import java.util.HashSet;
import java.util.Set;

public class LinkedList {
    int size;
    Node head;
    Node tail;

    public void Create(int nodeValue) {
        Node newNode = new Node();
        newNode.value = nodeValue;
        newNode.next = null;
        head = tail = newNode;
        size = 1;
    }

    public void Insert(int nodeValue) {
        if(head == null) {
            Create(nodeValue);
            return;
        }
        Node newNode = new Node();
        newNode.value = nodeValue;
        newNode.next = null;
        tail.next = newNode;
        tail = newNode;
        size++;
    }

    public void Traverse() {
        Node currentNode = head;
        for(int index = 0; index < size; index++) {
            System.out.print(currentNode.value);
            if(index != size - 1) {
                System.out.print(" -> ");
            }
            currentNode = currentNode.next;
        }
    }

//   Write a method to remove duplicates from an unsorted linked list.
//    public void DeleteDuplicates() {
//        Node currentNode = head;
//
//        while(currentNode != null) {
//            Node previousNode = currentNode;
//            Node nextNode = currentNode.next;
//            while(nextNode != null) {
//                if(currentNode.value == nextNode.value) {
//                    Node newNext = nextNode.next;
//                    if(nextNode.next == null){
//                        tail = previousNode;
//                        nextNode = nextNode.next;
//                    }
//                    else {
//                        nextNode.next = null;
//                        nextNode = newNext;
//                        previousNode.next = newNext;
//                    }
//                    size--;
//                }
//                else {
//                    previousNode = nextNode;
//                    nextNode = nextNode.next;
//                }
//            }
//            currentNode = currentNode.next;
//        }
//    }
    public void DeleteDuplicates() {
        HashSet<Integer> elements = new HashSet<>();
        Node currentNode = head;
        Node previousNode = head;
        while(currentNode != null) {
            if(elements.contains(currentNode.value)) {
                if(currentNode.next == null) {
                    tail = previousNode;
                    previousNode.next = null;
                    currentNode = null;
                }
                else {
                    previousNode.next = currentNode.next;
                    currentNode = currentNode.next;
                }
                size--;
            }
            else {
                elements.add(currentNode.value);
                previousNode = currentNode;
                currentNode = currentNode.next;
            }
        }
    }

    public Node NthToLast(int n) {
        int iteration = size - n;
        if(head == null) {
            System.out.println("List is empty");
            return null;
        }
        else if(size == 1){
            return head;
        }
        Node currentNode = head;
        for(int index = 0; index < iteration; index++) {
            currentNode = currentNode.next;
        }
        return currentNode;
    }

    public void Partition(int number) {
        Node currentNode = head;
        tail = head;

        while(currentNode != null) {
            Node next = currentNode.next;
            if(currentNode.value < number) {
                currentNode.next = head;
                head = currentNode;
            }
            else {
                tail.next = currentNode;
                tail = currentNode;
            }
            currentNode = next;
        }
        tail.next = null;
    }


}
