/*
    Clase Main.Java
    Practica 1
    Año 2023

    Pablo de la Iglesia Otero
    Victor Hernandez
 */
import java.util.ArrayList;
import java.util.Scanner;
/**
 * La clase Main es la principal
 *
 * @author Pablo de la Iglesia
 * @author Victor Hernandez
 * @version 26 de Marzo de 2023
 * @see Polinomio
 */
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n, elec;
        System.out.println("Comenzamos creando dos polinomios para sumarlos, restarlos y multiplicarlos");
        System.out.println("Se restara el primero menos el segundo");
        System.out.println("Luego se resolvera el primer polinomio a partir de un termino");
        System.out.println("Finalmente se intentaran resolver los polinomios si son de segundo grado");
        //Se crea un polinomio, y un array para los coeficientes
        Polinomio poli;
        ArrayList<Double> coef;
        coef= new ArrayList<>();
        System.out.println("Polinomio1:");
        System.out.println("Introduce el grado: ");
        //Guardamos el grado y hacemos un for de ese tamaño mas 1
        n= teclado.nextInt();
        for(int i=0;i<n+1;i++){
            //Guardamos coeficientes
            System.out.println("Introduce el coeficiente de grado "+i);
            coef.add(teclado.nextDouble());
        }
        //Incializamos con esos coeficientes
        poli=new Polinomio(coef);
        //Mostramos polinomio, grado y coeficientes
        System.out.println("Polinomio1: "+poli.toString()+", Grado: "+poli.getGrado()+", Coeficientes: "+poli.getCoef());
        System.out.println("Quieres anadir un termino al Polinomio 1? 1.Si 0.No");
        //Se pide si quieren cambiar un termino
        if(teclado.nextInt()==1){
            System.out.println("Introduce primero el grado y luego el termino: ");
            poli.nuevoTermino(teclado.nextInt(),teclado.nextDouble());
            System.out.println("Polinomio1: "+poli.toString()+", Grado: "+poli.getGrado()+", Coeficientes: "+poli.getCoef());
        }
        //Se crea otro polinomio
        System.out.println("Polinomio2: ");
        Polinomio poli2;
        coef= new ArrayList<>();
        System.out.println("Introduce el grado: ");
        n= teclado.nextInt();
        for(int i=0;i<n+1;i++){
            System.out.println("Introduce el coeficiente de grado "+i);
            coef.add(teclado.nextDouble());
        }
        poli2=new Polinomio(coef);
        System.out.println("Polinomio2: "+poli2.toString()+", Grado: "+poli2.getGrado()+", Coeficientes: "+poli2.getCoef());
        System.out.println("Quieres anadir un termino al Polinomio 2? 1.Si 0.No");
        if(teclado.nextInt()==1){
            System.out.println("Introduce primero el grado y luego el termino: ");
            poli.nuevoTermino(teclado.nextInt(),teclado.nextDouble());
            System.out.println("Polinomio2: "+poli.toString()+", Grado: "+poli2.getGrado()+", Coeficientes: "+poli2.getCoef());
        }
        //Se muestra creando 3 polinomios, la suma, resta y multiplicacion
        Polinomio poli3=poli.suma(poli2);
        System.out.println("Suma: "+poli3.toString());
        Polinomio poli4=poli.resta(poli2);
        System.out.println("Resta: "+poli4.toString());
        Polinomio poli5=poli.multiplicacion(poli2);
        System.out.println("Multiplicacion: "+poli5.toString());
        //Se pide un valor para la x y se da el resultado con el polinomio 1
        System.out.println("RESOLVER A PARTIR DE VALOR PARA X");
        System.out.println("Introduce el termino para x: ");
        System.out.println("Resultado: "+poli.resolverPoli(teclado.nextDouble()));
        //Se intentan resolver las dos ecuaciones
        System.out.println("RESOLVER ECUACION DE SEGUNDO GRADO");
        System.out.println("Polinomio 1: "+poli.resolve2grado());
        System.out.println("Polinomio 2: "+poli.resolve2grado());
    }
}