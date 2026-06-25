import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = 0;
        do {
            if  (number < 0 ) {
                System.err.println("So nhap vao khong hop le");
            }
            System.out.print("Nhap so nguyen duong: ");
            number = Integer.parseInt(input.nextLine());
        }while (number < 0);

        System.out.printf("Cac so Armstrong trong khoang 0 den %d la: ", number);

         for (int i = 0; i <= number; i++) {
             int k = 0;
             int cnt_number = i;
             while (cnt_number > 0) {
                 cnt_number /= 10;
                 k++;
             }

             int sum = 0;
             cnt_number = i;
             while (cnt_number > 0) {
                 int digit = cnt_number % 10;
                 int digit_pow = 1;
                 cnt_number /= 10;
                for(int j = 0; j < k; j++) {
                    digit_pow *= digit;
                }
                sum += digit_pow;
             }

            if (sum == i)
            {
                System.out.print(sum + " ");
            }
         }

    }
}
