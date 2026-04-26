public class Logical {

    int age =20;
    boolean hasTicket=true;

    void enterToCinema(){
        if (age>=18 && hasTicket){
            System.out.println("enter");
        }else if (age<18 || !hasTicket){
            System.out.println("cant enter");
        }
    }
}
