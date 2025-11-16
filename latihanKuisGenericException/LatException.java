import java.util.InputMismatchException;
import java.util.Scanner;

class NegativeNumberExc extends Exception {
    public NegativeNumberExc(String message) {
        super(message);
    }
}

public class LatException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("masukkan angka positif: ");
            int number = sc.nextInt();

            if (number < 0) {
                throw new NegativeNumberExc("error angka tidak boleh negatif");
            }

            System.out.println("sukses");
        } catch (NegativeNumberExc e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) { // otomatis throw klo input yg kt masukkin non int (mis. int) itu bawaan dr javanya buat scanner
            System.out.println("error input harus int");
        }
    }
}
