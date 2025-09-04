public class Customqueue {
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;
    int end = 0;

    public Customqueue() {
        this(DEFAULT_SIZE);
    }

    public Customqueue(int size) {
        this.data = new int[size];
    }

    public boolean insert(int item) {

        if (isfull()) {
            return false;
        }

        data[end++] = item;
        return true;
    }

    public int remove() throws Exception {
        if (isEmpty()) {
            throw new Exception("the queue is empty");
        }
        int removed = data[0];
        for (int i = 1; i <end; i++) {
            data[i - 1] = data[i];
        }
        end--;
        return removed;
    }

    private boolean isfull() {
        return end == data.length;
    }

    private boolean isEmpty() {
        return end == 0;
    }

    public int peek() throws Exception {
        if (isEmpty()) {
            throw new Exception("the peek is not available!");
        }
        return data[0];
    }

    public void display(){
        for(int i=0; i<end; i++){
            System.out.print(data[i]+"->");
        }
        System.out.println("end");
    }

    public static void main(String[] args) throws Exception{

        Customqueue queue=new Customqueue(20);

        queue.insert(10);
        queue.insert(20);
        queue.insert(30);
        queue.insert(40);
        queue.insert(50);


        System.out.println(queue.remove());
        queue.display();


    }
}