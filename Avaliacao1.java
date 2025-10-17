import java.util.Scanner;

public class Avaliacao1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Entrada da temperatura em Celsius

        System.out.print("Digite a temperatura em Celsius:");

        double celsius = sc.nextDouble();

        //Conversoes

        double fahrenheit = (celsius * 9 / 5) + 32;

        double kelvin = celsius + 273.15;

        //saida formatada

        System.out.println("\n--Conversao de TEmperaturas ---");

        System.out.printf("Temperatura em CElsius: %.2f c%n", celsius);

        System.out.printf("Temperatura em Fahrenheit:%.2f f%n", fahrenheit);

        System.out.printf("Temperatura em kelvin:%.2fk%n", kelvin);


        sc.close();
    }
}







