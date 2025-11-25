import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int grado1;

        System.out.println("Digite el grado del polinomio: ");
        grado1 = teclado.nextInt();
        double Datos1 [] = new double[grado1 + 1];
        for (int i = 0; i <= grado1; i++) {
            System.out.print("Introduce el coeficiente de x^" + i + ": ");
            Datos1[i] = teclado.nextDouble();
        }
        Polinomio polinomio = new Polinomio(Datos1);
        polinomio.Operacion1();
        polinomio.Operacion2();
        polinomio.Operacion3();
        polinomio.Operacion5();
        polinomio.Operacion7();
        polinomio.Operacion8();
        polinomio.Operacion9(Datos1);




    }
}