package WEEK6;
abstract class VijayShenker{
   abstract void helicoptershort();
   void drive(){
       System.out.println("I know drive");
   }

}
class Dhoni extends VijayShenker{

    @Override
    void helicoptershort() {
        System.out.println("I know helicopter short");
    }
}


public class CricketEX {
    public static void main(String[] args) {
        VijayShenker obj= new Dhoni();
        obj.helicoptershort();
        obj.drive();;


    }
}
