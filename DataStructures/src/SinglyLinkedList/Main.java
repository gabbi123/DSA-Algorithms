package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList sLL = new SinglyLinkedList();
        //sLL.CreateSinglyLinkedList(5);
//        sLL.Insert(0, 0);
//        sLL.Insert(1, 1);
//        sLL.Insert(2,2);
//        sLL.Insert(3, 3);
//        sLL.Insert(4, 3);

//        sLL.Push(11);
//        sLL.Push(22);

//        System.out.println("Before deleting");
//        sLL.Traverse();
//
//        System.out.println(sLL.Pop().value);
//        System.out.println(sLL.size);
//        System.out.println(sLL.Pop().value);
//        System.out.println(sLL.size);
//        System.out.println(sLL.Pop().value);
//        System.out.println(sLL.size);
//        System.out.println(sLL.Pop().value);
//        System.out.println(sLL.size);
//        System.out.println(sLL.Pop().value);
//        System.out.println(sLL.size);
//        System.out.println(sLL.Search(4));
//        System.out.println(sLL.Search(8));

//        sLL.Delete(2);
//        System.out.println("After deleting");
//        sLL.Traverse();
//
//        sLL.deleteSLL();
//        System.out.println("After deleting entire linked list");
//        sLL.deleteSLL();

//        SinglyLinkedList singlyLinkedList = new SinglyLinkedList();
//        singlyLinkedList.Push(5);  // Success
//        singlyLinkedList.Push(10);  // Success
//        singlyLinkedList.Push(15);  // Success
//        singlyLinkedList.Push(20);  // Success
//
//        singlyLinkedList.insert(12, 2);  // True
//        singlyLinkedList.insert(13, 100); // False
//        System.out.println(singlyLinkedList.size);         // 5
//        System.out.println(singlyLinkedList.head.value);      // 5
//        System.out.println(singlyLinkedList.head.next.value);   // 10
//        System.out.println(singlyLinkedList.head.next.next.value);  // 12
//        singlyLinkedList.Traverse();

        SinglyLinkedList singlyLinkedList = new SinglyLinkedList();
        singlyLinkedList.Push(5);  // Success
        singlyLinkedList.Push(10);  // Success
        singlyLinkedList.Push(15);  // Success
        singlyLinkedList.Push(20);  // Success
        singlyLinkedList.Push(25);  // Success

        System.out.println(singlyLinkedList.get(0).value);    // 5
        System.out.println(singlyLinkedList.get(1).value);    // 10
        System.out.println(singlyLinkedList.get(2).value);   // 15
        System.out.println(singlyLinkedList.get(3).value);    // 20
        System.out.println(singlyLinkedList.get(4).value);    // Null

        singlyLinkedList.Traverse();
//        singlyLinkedList.rotate(2);
//        singlyLinkedList.Traverse();

//        singlyLinkedList.Set(0,10);  // True
//        singlyLinkedList.Set(1,20);  // True
//        singlyLinkedList.Set(4,50);
//        singlyLinkedList.Traverse();

        System.out.println(singlyLinkedList.Remove(2).value); // 15
        singlyLinkedList.Remove(100); // null
        System.out.println(singlyLinkedList.size);// 4
        System.out.println(singlyLinkedList.head.value);   // 5
        System.out.println(singlyLinkedList.head.next.value);  // 10
        System.out.println(singlyLinkedList.head.next.next.value);  // 20
        singlyLinkedList.Traverse();

    }
}
