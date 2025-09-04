public class LinkdList {
    Node head;
    Node tail;
    int size;
    public LinkdList(){
        this.size=0;
    }
     public class Node {
         int value;
         Node next;

         public Node(int value) {
             this.value = value;
         }
         public Node(int value, Node next){
             this.value=value;
             this.next=next;
         }
     }

     public void insertFirst(int value){
        Node node=new Node(value);
        if(head==null){
            head=node;
            return;
        }
        node.next=head;
        head=node;
     }
     public void insertLast(int value){
        Node node=new Node(value);
         if(head==null){
             head=node;
             return;
         }
         Node temp=head;
         while(temp.next!=null){
             temp=temp.next;
         }
         temp.next=node;
     }
     public void printList(){
         if(head==null) {
             System.out.println("list is empty");
             return;
         }
         Node temp=head;
         while(temp!=null){
             System.out.print(temp.value +" -> ");
             temp=temp.next;

         }
         System.out.print("null");



     }

     public void insertmid(int value, int index){
        if(index==0){
            insertFirst(value);
            return;
        }
        if(index==size){
            insertLast(value);
            return;
        }
        Node temp=head;
        for(int i=1; i<index; i++){
            temp=temp.next;
        }

         Node node=new Node(value, temp.next);
        temp.next=node;
        size++;
    }

    public int deleteFirst(){
        int val= head.value;
        if(head==null){
            System.out.println("list is empty");
            return -1;
        }
        head=head.next;
        size--;
        return val;
    }
    public int deleteLast(){
        if(head==null){
            System.out.println("list is empty");
        }
        if(head.next==null){
            head=null;
            tail=null;
        }
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
         int val=temp.next.value;
        temp.next=null;
   return val;
    }

//    public int deleteMid(int index){
//        if(head==null){
//            System.out.println("list is empty");
//        }
//        if(head.next==null){
//            head=null;
//            tail=null;
//        }
//
//        Node temp=head;
//        int val=temp.next.value;
//        while(temp.next.value==index){
//            temp=temp.next;
//        }
//        temp.next=temp.next.next;
//
//return val;
//    }
public int deleteMid(int index){
        if(index==0){
            deleteFirst();
        }
        if(index==size-1){
            deleteLast();
        }
        Node prev=get(index-1);
    int val=prev.next.value;
        prev.next=prev.next.next;
    return val;
}

    public Node get(int index){
        Node temp=head;
        for(int i=0; i<index; i++){
            temp=temp.next;
        }
        return temp;
    }

    public Node find(int value){
        Node temp=head;
        while(temp!=null){
            if(temp.value==value){
                return temp;
            }
            temp=temp.next;
        }
        return null;
    }


 public static void main(String[] args) {
        LinkdList list=new LinkdList();
        list.printList();
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(1);
        list.insertLast(4);
        list.insertLast(5);
        list.insertmid(8, 3);
     list.printList();
     System.out.println();
     System.out.println("delete first node");
     System.out.println(list.deleteFirst());
     list.printList();
     System.out.println();
     System.out.println("delete last node");

     System.out.println(list.deleteLast());


     list.printList();
     System.out.println();
     System.out.println("delete last node");
     System.out.println(list.deleteMid(2));
     list.printList();
     System.out.println(list.find(3));
    }

}
