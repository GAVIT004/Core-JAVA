package Basicsjava.InnerClasses.Anonymous;

class Popcorn{

    public void taste(){
        System.out.println("Salty");
    }
    //100 more methods
}

public class Program1 {

    public static void main(String[] args) {

        Popcorn popcorn=new Popcorn(){

            public void taste(){
                System.out.println("Spicy");
            }
        };

        popcorn.taste();
        Popcorn popcorn1=new Popcorn();
        popcorn1.taste();

        Popcorn popcorn2=new Popcorn(){

            public void taste(){
                System.out.println("Sweet");
            }
        };

        popcorn2.taste();
        System.out.println(popcorn.getClass().getName());
        System.out.println(popcorn1.getClass().getName());
        System.out.println(popcorn2.getClass().getName());
    }
}
