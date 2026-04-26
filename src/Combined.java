public class Combined {

    void combined() {

        for (int j = 1; j <= 20; j ++) {
            if (j % 3 == 0 && j % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (j % 3 == 0) {
                System.out.println("Fizz");
            } else if (j % 5 == 0) {
                System.out.println("Buzz");
            }else {
                System.out.println(j);
            }
        }
    }
}
