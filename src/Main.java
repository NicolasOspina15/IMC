import java.util.*;

public class Main {
    public static void main(String[] args) {

        System.out.println(menu());

    }

    public static String menu () {
        Scanner teclado = new Scanner (System.in);
        int opcion;

        do {
            System.out.println("-----Escoje la opcion que desees realizar-----");
            System.out.println("1. 2 dados");
            System.out.println("2. 3 dados");
            System.out.println("3. Calculadora IMC");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println(dados());
                    break;
                case 2:
                    System.out.println(tresDados());
                    break;
                case 3:
                    System.out.println(IMC());
            }
        } while (opcion != 0); {

        }
        return "";
    }

    public static String dados () {

        Random aleatorio=new Random();
        int D1, D2, sumaD1=0, sumaD2=0;

        for (int i=1; i<=20; i++) {

            D1=aleatorio.nextInt((6-1)+1)+1;
            System.out.println("Numero generado");
            sumaD1+=D1;
            System.out.println(+D1);

            D2=aleatorio.nextInt((6-1)+1)+1;
            System.out.println("Numero generado");
            sumaD2+=D2;
            System.out.println(+D2);
        }

        System.out.println("Suma de D1: "+sumaD1);
        System.out.println("Suma de D2: "+sumaD2);

       if (sumaD1>sumaD2){
           System.out.println("El ganador es: dado1");
       } else {
           System.out.println("El ganador es: dado2");
       }
    return "";
    }

    public static String tresDados () {

        Random aleatorio=new Random();
        int D1, D2, D3, sumaD1=0, sumaD2=0, sumaD3=0;

        for (int i=1; i<=20; i++) {

            D1=aleatorio.nextInt((6-1)+1)+1;
            System.out.println("Numero generado");
            sumaD1+=D1;
            System.out.println(+D1);

            D2=aleatorio.nextInt((6-1)+1)+1;
            System.out.println("Numero generado");
            sumaD2+=D2;
            System.out.println(+D2);

            D3=aleatorio.nextInt((6-1)+1)+1;
            System.out.println("Numero generado");
            sumaD3+=D3;
            System.out.println(+D3);
        }

        System.out.println("Suma de D1: "+sumaD1);
        System.out.println("Suma de D2: "+sumaD2);
        System.out.println("Suma de D3: "+sumaD3);

        if (sumaD1>sumaD2 && sumaD1>sumaD3) {
            System.out.println("Ganador: dado 1");
            if (sumaD2>sumaD3) {
                System.out.println("Medio: dado 2");
                System.out.println("Peor: dado 3");
            } else {
                System.out.println("Medio: dado 3");
                System.out.println("Peor: dado 2");
            }
        } else if (sumaD2>sumaD1 && sumaD2>sumaD3) {
            System.out.println("Ganador: dado 2");
            if (sumaD1>sumaD3) {
                System.out.println("Medio: dado 1");
                System.out.println("Peor: dado 3");
            } else {
                System.out.println("Medio: dado 3");
                System.out.println("Peor: dado 1");
            }
        } else {
            System.out.println("Ganador: Dado 3");
            if (sumaD1>sumaD2) {
                System.out.println("Medio: dado 1");
                System.out.println("Peor: dado 2");
            } else {
                System.out.println("Medio: dado 2");
                System.out.println("Peor: dado 1");
            }
        }
        return "";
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