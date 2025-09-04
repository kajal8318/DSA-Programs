public class CircularLL {
    Node head;
  Node tail;
    int size;
    public CircularLL(){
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

    public void insert(int val){
        Node node =new Node(val);
        if(head==null){
            head=node;
            tail=node;
        }
        tail.next=node;
        node.next=head;
        tail=node;
    }

    public void delete(int value){
        Node node=head;
        if(node==null){
            return;
        }
        if(node.value==value){
            head=head.next;
            tail.next=head;
            return;
        }
        do{
            Node n=node.next;
            if(n.value==value){
                node.next=n.next;
                break;
            }
            node=node.next;
        }while(node!=head);
    }

    public void display(){
        Node node =head;
        if(head!=null){
            do{
                System.out.print( node.value+"-->");
                node=node.next;
            }while(node!=head);
        }
        System.out.println("head");
    }

    public static void main(String[] args) {
        CircularLL cll=new CircularLL();
        cll.insert(10);
        cll.insert(20);
        cll.insert(30);
        cll.insert(40);
        cll.insert(50);
        cll.display();
        cll.delete(40);
        System.out.println();
        cll.display();
    }
}
