package LinkedListProblems;

public class Main {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.Create(0);
        ll.Insert(1);
        ll.Insert(0);
        ll.Insert(3);
        ll.Insert(2);
        ll.Insert(0);
        ll.Insert(3);
        ll.Traverse();
        System.out.println();
//        ll.DeleteDuplicates();
//        ll.Traverse();

        System.out.println(ll.NthToLast(1).value);

        ll.Partition(3);
        ll.Traverse();

    }
}
