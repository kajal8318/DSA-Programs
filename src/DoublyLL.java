public class DoublyLL {
    Node head;
    Node tail;
    int size;

    public DoublyLL(){
        this.size=0;
    }
    public class Node {
        int value;
       Node next;
       Node pre;

        public Node(int value) {
            this.value = value;
        }
        public Node(int value, Node next, Node pre){
            this.value=value;
            this.next=next;
            this.pre=pre;
        }
    }
    public void insertFirst(int value){
       Node node=new Node(value);
        if(head==null){
            head=node;
            node.pre=null;
            node.next=null;
            return;
        }
        node.next = head;
        head.pre=node;
        node.pre = null;
        head = node;
    }
    public void insertLast(int value) {
        Node node = new Node(value);
        Node temp=head;
        node.next=null;
        if (head == null) {
            node.pre=null;
            head = node;
            return;

        }
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=node;
        node.pre=temp;

    }

    public Node find(int value){
        Node node=head;
        while(node.next!=null){
            if(node.value==value){
                return node;
            }
            node=node.next;
        }

       return null;
    }

    public void insert(int after, int val) {
        Node p = find(after);
        if (p == null) {
            System.out.println("list is empty");
            return;
        }
        Node node = new Node(val);
        node.next = p.next;
        p.next = node;
        node.pre = p;
        if (node.next != null) {
            node.next.pre = node;
        }
    }

    public void display(){
        Node first=head;
        Node last=null;
        while(first!=null){
            System.out.print(first.value+"-->");
            last=first;
            first=first.next;
        }
        System.out.println("end");

        System.out.println("Display reverse");
        while(last!=null){
            System.out.print(last.value +"-->");
            last=last.pre;
        }
        System.out.println("start");

    }

    public static void main(String[] args) {
        DoublyLL dll=new DoublyLL();
        dll.insertFirst(10);
        dll.insertFirst(20);
        dll.insertFirst(30);
        dll.insertFirst(40);
        dll.insertFirst(50);

        dll.display();
        dll.insertLast(60);


        dll.display();
        dll.insert(30, 35);
        dll.display();


    }

}
