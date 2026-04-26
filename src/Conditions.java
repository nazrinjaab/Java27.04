public class Conditions {


   int score=99;


     void checkScore(){
    if (score >= 90){
        System.out.println("Grade:A");
    }else if (score>=70){
        System.out.println("Grade:B");
    }else if (score>=50) {
        System.out.println("Grade:C");
    }else {
        System.out.println("Grade:F");
    }
    }
}
