import java.util.Scanner;

public class ornek1 {
    public static void main(String[] args) {
		try (Scanner input = new Scanner(System.in)) {
			System.out.print("Üçgenin yüksekliğini giriniz..:");
			int h = input.nextInt();
			System.out.print("Üçgenin taban değerini giriniz..:");
			int a = input.nextInt();
			
			double alan = h*a/2;
			System.out.println("üçgenin alanı..:"+alan);
		}
		
	}
}
