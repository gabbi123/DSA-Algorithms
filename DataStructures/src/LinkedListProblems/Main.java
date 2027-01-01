package LinkedListProblems;

public class Main {
    public static void main(String[] args) {
//        LinkedList ll = new LinkedList();
//        ll.Create(0);
//        ll.Insert(1);
//        ll.Insert(0);
//        ll.Insert(3);
//        ll.Insert(2);
//        ll.Insert(0);
//        ll.Insert(3);
//        ll.Traverse();
//        System.out.println();
//        ll.DeleteDuplicates();
//        ll.Traverse();

//        System.out.println(ll.NthToLast(1).value);
//
//        ll.Partition(3);
//        ll.Traverse();

        LinkedList llA = new LinkedList();
        llA.Insert(3);
        llA.Insert(1);
        llA.Insert(5);
        llA.Insert(9);

        LinkedList llB = new LinkedList();
        llB.Insert(2);
        llB.Insert(4);
        llB.Insert(6);

        addSameNode(llA, llB, 7);
        addSameNode(llA, llB, 2);
        addSameNode(llA, llB, 1);

        llA.Traverse();
        System.out.println();
        llB.Traverse();
        System.out.println();
        Node inter = Intersection(llA, llB);
        System.out.println(inter.value);
    }

    static void addSameNode(LinkedList llA, LinkedList llB, int nodeValue) {
        Node newNode = new Node();
        newNode.value = nodeValue;
        llA.tail.next = newNode;
        llA.tail = newNode;
        llB.tail.next = newNode;
        llB.tail = newNode;
    }

    // Intersection
    public static Node Intersection(LinkedList llA, LinkedList llB) {
        int llASize = llA.size;
        int llBSize = llB.size;
        Node headA = llA.head;
        Node headB = llB.head;
        int size;

        if(llASize > llBSize) {
            for(int index = 0; index < llASize - llBSize; index++) {
                headA = headA.next;
            }
            size = llBSize;
        }
        else {
            for(int index = 0; index < llBSize - llASize; index++) {
                headB = headB.next;
            }
            size = llASize;
        }

        for(int index = 0; index < size; index++) {
            if(headA.next == headB.next){
                return headA.next;
            }
            headA = headA.next;
            headB = headB.next;
        }
        System.out.println("No intersection between two lists");
        return null;
    }
}
