package CircularSinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularSinglyLinkedList cSLL = new CircularSinglyLinkedList();
        cSLL.Create(0);
//        System.out.println(cSLL.head.value);
//        System.out.println(cSLL.size);

        cSLL.Insert(1, 1);
        cSLL.Insert(2,2);
        cSLL.Insert(3, 2);
        cSLL.Insert(4, 0);
        System.out.println(cSLL.tail.value);

        cSLL.Traverse();

        System.out.println();

//        cSLL.Search(1);
//        cSLL.Search(4);
//        cSLL.Search(11);
//        cSLL.Search(2);

//        cSLL.Delete(0);
//        cSLL.Traverse();
//        System.out.println();
//        System.out.println("tail -" + cSLL.tail.value);
//        System.out.println("head -" + cSLL.tail.next.value);

        cSLL.DeleteCSLL();
        cSLL.Traverse();
    }
}
