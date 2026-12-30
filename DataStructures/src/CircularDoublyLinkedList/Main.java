package CircularDoublyLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularDoublyLinkedList cdll = new CircularDoublyLinkedList();
//        Node head = cdll.Create(5);
//        System.out.println(head.value);
        cdll.Insert(0, 0);
        cdll.Insert(1, 1);
        cdll.Insert(2, 2);
        cdll.Insert(3, 3);
        cdll.Insert(4, 0);
        cdll.Insert(5, 2);

        cdll.Traverse();
        System.out.println();
//        cdll.ReverseTraversal();

//        cdll.Search(33);

//        cdll.Delete(3);
//        cdll.Traverse();
        cdll.DeleteCDLL();
        cdll.Traverse();
    }

}
