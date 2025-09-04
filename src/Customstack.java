public class Customstack {
    protected int[] data;
    private static final int DEFAULT_SIZE=10;
    int ptr=-1;

    public Customstack(){
        this(DEFAULT_SIZE);
    }
    public Customstack(int size){
        this.data=new int[size];
    }

    public boolean push(int item){

        if(isfull()){
            return false;
        }
        ptr++;
        data[ptr]=item;
        return true;
    }

    public int pop() throws Exception{
        if(isEmpty()){
           throw new Exception("statc is empty");
        }
        return data[ptr--];
    }

    private boolean isfull() {
        return ptr==data.length-1;
    }

    private boolean isEmpty(){
        return ptr==-1;
    }
    public int peek()  throws Exception{
        if(isEmpty()){
            throw new Exception("the peek is not available!");
        }
        return data[ptr];
    }

    public static void main(String[] args) throws Exception{
        Customstack stack=new Customstack(20);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        stack.push(60);


        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.peek());
    }
}
