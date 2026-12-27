package DoublyLinkedList;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();
//        System.out.println(dll.Create(5).value);
        dll.Insert(0, 0);
        dll.Insert(1, 1);
        dll.Insert(2, 2);
        dll.Insert(3, 5);
        dll.Insert(4, 2);
        dll.Insert(6, 0);

//        dll.Traverse();
//        System.out.println();
//        dll.ReverseTraverse();
//        System.out.println();

//        dll.Search(3);

        dll.Traverse();
        System.out.println();
//        dll.Delete(3);
        dll.DeleteDLL();
        dll.Traverse();
    }
}
