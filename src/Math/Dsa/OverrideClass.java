
//package Math.Dsa;
//
//import java.util.ArrayList;
//
//public class OverrideClass {
//    void accelerate(){
//        System.out.println("car is accelerating..");
//    }
//
//    ArrayList<Integer> numbers=new ArrayList<>();
//    numbers.add(1.....10);
//    for( Integer num: numbers){
//        if(num%2==0){
//            System.out.println(num + "is even oter");
//        }
//    }
//
//
//
//    void brake(){
//        System.out.println("car is braking..");
//    }
//}
//class overrideSubClass extends OverrideClass{
//    void accelerate(){
//        System.out.println(" second car is more accelerate..");
//    }
//    void Brake
//}
//books (book_id, title, author_id, price, category)
//2.	authors (author_id, name, country)
//3.	orders (order_id, book_id, quantity, order_date)
//4.	customers (customer_id, name, email)
//
//    create table books(book_id int PRIMARY KEY, title varchar(20), author_id int, price int, category varchar(30));
//
//select * from books where books>5000;
//
//select b.book_id, b.price , a.name from books b join authors a on author_id=a.author_id
//
//
//publid interface operation {
//    int calc(int a, int b);
//}
//
//
//public class addition implements operation{
//    int calc(int a, int b){
//        return a+b;
//    }
//}
//public class sub implements operation{
//    int calc(int a, int b){
//        return a-b;
//    }
//    public class Multilication implements operation{
//        int calc(int a, int b){
//            return a*b;
//        }
//
//
//        Operation add= new Addition();
//        Operation add= new Addition();