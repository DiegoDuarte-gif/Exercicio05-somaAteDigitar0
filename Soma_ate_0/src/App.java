// Nome: Diego Ferreira Duarte
// Matrícula: 1261933438
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);      
        double somatotal = 0;
        double num = -1; 
        while (num != 0) {
            System.out.print("Digite um numero para soma (0 para encerrar): ");  
            num = scanner.nextDouble();
            if (num != 0) {
                somatotal += num;
            }
        }       
        System.out.println("A soma total é: " + somatotal);
        System.out.println("Programa encerrado.");
        
        scanner.close();
    }
}
