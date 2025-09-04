package Thread;

public class Firstprogram extends Thread{
    @Override
    public void run() {

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);


        }
    }

    public static void main(String[] args) throws InterruptedException {
        Firstprogram t1=new Firstprogram();
        t1.start();
        t1.join();
        System.out.println(t1.getState());
        System.out.println("hello");


    }
}
