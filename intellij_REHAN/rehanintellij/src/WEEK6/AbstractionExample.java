package WEEK6;
abstract class Rehan{
abstract void engine();

}
class Venkat extends Rehan{


    @Override
    void engine() {
        System.out.println("I konow how engine works");
    }
}


public class AbstractionExample {
    public static void main(String[] args) {
        Rehan obj=new Venkat();
        obj.engine();

    }
}
/*
Abstraction - 2 types
abstract class
interface
hiding implementation,showing only essential parts

Note:
if there  is 1 abstract class or 1 interface
there should be atleast 1 class which implements it
 */