import java.util.Scanner;

public class Polinomio {
    private double Datos1[];
    public Polinomio(double Datos1[]) {
        this.Datos1 = Datos1;
    }
    public void Operacion1() {
        String polinomio = "";
        for (int i = 0; i < Datos1.length; i++) {
            if (Datos1[i] != 0) {
                polinomio += Datos1[i] + "x^" + i + " + ";
            }
        }
        System.out.println(polinomio);
    }
    public void Operacion2() {
        double termino;
        termino = Datos1[0];

        System.out.println("El polinomio de grado 0 (termino independiente) es: " + termino + "x^0");
    }

    public void Operacion3() {
        int grado2;
        System.out.println("Digite el grado del segundo polinomio: ");
        grado2 = teclado.nextInt();
        double Datos2 [] = new double[grado2+ 1];
        for (int i = 0; i <= grado2; i++) {
            System.out.print("Introduce el coeficiente de z^" + i + ": ");
            Datos2[i] = teclado.nextDouble();
        }
        String polinomio1 = "",polinomio2 = "";
        if(Datos1.length > Datos2.length) {
            for (int i = 0; i < Datos1.length; i++) {
                if (Datos1[i] != 0) {
                    polinomio1 += Datos1[i] + Datos2[i] + "x^" + i + " + ";
                    polinomio2 += Datos1[i] - Datos2[i] + "x^" + i + " + ";
                }
            }
        }
        else {
            for (int i = 0; i < Datos2.length; i++) {
                if (Datos2[i] != 0) {
                    polinomio1 += Datos1[i] + Datos2[i] + "x^" + i + " + ";
                    polinomio2 += Datos1[i] - Datos2[i] + "x^" + i + " + ";
                }
            }
        }
        System.out.println("La suma del primer polinomio mas el segundo es: " + polinomio1);
        System.out.println("La resta del primer polinomio menos el segundo es: " + polinomio2);
    }
    Scanner teclado = new Scanner (System.in);
        public void Operacion5() {
        double num1, valor = Datos1[0];
        System.out.print("Introduce un valor de x (Para resolver el primer polinomio): ");
        num1 = teclado.nextDouble();
        for (int i = 1; i < Datos1.length; i++) {
            if (Datos1[i] != 0) {
                valor += (Datos1[i]* num1);
            }
        }
        System.out.println("Para x = " + num1 + " el resultado es " + valor);

    }

    public void Operacion7() {
        int grado1 = Datos1.length - 1;
        System.out.println("El grado del polinomio es: " + grado1);
    }
    public void Operacion8() {
        String polinomio = "";
        System.out.println("Los coeficientes del polinomio (ordenados de menor a mayor) son: ");
        for (int i = 0; i < Datos1.length; i++) {
            if (Datos1[i] != 0) {
                polinomio += Datos1[i] + ", ";
            }
        }
        System.out.println(polinomio);


    }
    public static double[] Operacion9(double Datos1[]) {
        double soluciones[] = new double[2];
        if (Datos1.length - 1 == 2){

            soluciones[0] = ((-Datos1[1]) + Math.sqrt(Math.pow(Datos1[1], 2) - (4 * Datos1[2] * Datos1[0]))) / (2 * Datos1[2]);
            soluciones[1] = ((-Datos1[1]) - Math.sqrt(Math.pow(Datos1[1], 2) - (4 * Datos1[2] * Datos1[0]))) / (2 * Datos1[2]);
        }
        System.out.println("x=" + soluciones[0] + " y x=" + soluciones[1]);
        return soluciones;



    }




}
