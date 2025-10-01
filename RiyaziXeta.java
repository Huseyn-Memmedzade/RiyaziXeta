package yenipabka;

public class RiyaziXeta {

    public static void main(String[] args) {
        try {


            int a = 10 / 0;

        } catch (ArithmeticException e) {
            System.out.println("0-a bolmek olmaz");
        } finally {
            System.out.println("Kod bitdi");
        }
    }


}
