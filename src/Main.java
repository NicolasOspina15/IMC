import java.util.*;

public class Main {
    public static void main(String[] args) {

        System.out.println(IMC());

    }


    public static String IMC() {

        Scanner teclado = new Scanner(System.in);

        double masa = 0;
        double peso = 0;
        double estatura = 0;

        System.out.println("Bienvenido a la calculadora");

        System.out.println("Ingrese su peso");
        peso = teclado.nextDouble();
        System.out.println("Ingrese su estatura");
        estatura = teclado.nextDouble();

        masa = peso /(Math.pow(estatura,2));


        if (masa < 18.5){
            System.out.println("Usted tiene el peso bajo");
        }  else if (masa >= 18.5 && masa < 24.9) {
            System.out.println("Usted tiene el peso normal");
        }  else if (masa >= 25  && masa < 26.9) {
            System.out.println("Usted tiene sobrepeso grado 1");
        }  else if (masa >= 27  && masa < 29.9) {
            System.out.println("Usted tiene sobrepeso grado 2");
        }  else if (masa >= 30  && masa < 34.9) {
            System.out.println("Usted tiene obesidad de tipo 1");
        }  else if (masa >= 35  && masa < 39.9) {
            System.out.println("Usted tiene obesidad de tipo 2");
        }  else if (masa >= 40  && masa < 49.9) {
            System.out.println("Usted tiene obesidad de tipo 3 y es mórbida");
        } else if (masa > 50) {
            System.out.println("Obesidad de tipo 4, obesidad extrema");
        }
        return "Tu peso es: " +peso+ " Tu estatura es: " +estatura+ " Tu masa es: " +masa;
    }

}