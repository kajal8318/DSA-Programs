public class LinkListed {
    Node head;
    Node tail;
    int size;
    public LinkListed(){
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
    public void deleteDuplicates() {
       Node node=head;
        if(node==null){
            System.out.println("list is empty");
            return;

        }
        while(node.next!=null){
            if(node.value==node.next.value){
                node.next=node.next.next;
                size--;

            }else{
                node=node.next;
            }

        }

        tail=node;
        tail.next=null;

    }
    public void printList() {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;

        }
        System.out.print("null");
    }
    public static void main(String[] args) {
        LinkListed list=new LinkListed();
        list.insertFirst(4);
        list.insertFirst(4);
        list.insertFirst(3);
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(1);
        list.insertFirst(1);

        list.printList();
        System.out.println();
        list.deleteDuplicates();
        list.printList();

    }
}
