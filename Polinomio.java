/*
    Clase Polimonio.Java
    Practica 1
    Año 2023

    Pablo de la Iglesia Otero
    Victor Hernandez
 */

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * La clase Polinomio permite disponer de un conjunto de coeficientes
 * y se guardan en un Array para poder utilizarlo en las funciones
 *
 * @author Pablo de la Iglesia
 * @author Victor Hernandez
 * @version 26 de Marzo de 2023
 */

public class Polinomio {
    /**
     * Array de todos los coeficientes del Polinomio
     */
    private ArrayList<Double> coef;

    /**
     * Constructor a partir de un array dado de coeficientes
     * @param coef
     */
    public Polinomio(ArrayList<Double> coef) {
        this.coef=new ArrayList<>(coef);

    }

    /**
     * Constructor para polinomio vacio
     */
    public Polinomio() {
        this.coef=new ArrayList<>();

    }

    /**
     * Suma el polinomio actual con uno dado resultando un tercero
     * @param poli
     * @return poli2
     */
    public Polinomio suma(Polinomio poli){
        int n, n2;
        Polinomio poli2;
        poli2=new Polinomio(); //Se crea Polinomio nuevo

        //Si el polinomio dado es de mayor grado del actual
        if(poli.coef.size()>coef.size()){
            poli2=new Polinomio(poli.coef); //Se inicializa a partir del polinomio dado
            for(int i=0;i<coef.size();i++){
                //Se pone en la posicion correspondiente la suma de los coeficientes
                poli2.coef.set(i,poli.coef.get(i)+coef.get(i));
            }
            return poli2;
        }
        //Si el polinomio actual es de mayor grado del dado
        else{
            poli2=new Polinomio(coef);
            for(int i=0;i<poli.coef.size();i++){
                poli2.coef.set(i,poli.coef.get(i)+coef.get(i));
            }
            return poli2;
        }



    }

    /**
     * Resta el actual polinomio menos uno dado resultando un tercero
     * Funcion muy parecida a la de sumar
     * @param poli
     * @return poli2
     */
    public Polinomio resta(Polinomio poli){
        int n, n2;
        Polinomio poli2;
        poli2=new Polinomio();


        if(poli.coef.size()>coef.size()){
            poli2=new Polinomio();
            //Se ponen todos los terminos en negativo
            for(int i=0;i<poli.coef.size();i++){
                poli2.coef.add(-poli.coef.get(i));
            }
            for(int i=0;i<coef.size();i++){
                poli2.coef.set(i,coef.get(i)-poli.coef.get(i));
            }
            return poli2;
        }
        else{
            poli2=new Polinomio(coef);
            for(int i=0;i<poli.coef.size();i++){
                poli2.coef.set(i,coef.get(i)-poli.coef.get(i));
            }
            return poli2;
        }



    }

    /**
     * Multiplicacion del polinomio actual con uno dado para resultar un tercero
     *
     * @param poli
     * @return poli2
     */
    public Polinomio multiplicacion(Polinomio poli){
        Polinomio poli2;
        poli2=new Polinomio();
        //Se ponen todos los terminos a cero con el tamaño que tendra el polinomio resultante
        for(int i=0;i<(coef.size()-1)+(poli.coef.size()-1)+1;i++){
            poli2.coef.add(0.00);
        }
        //For del tamaño del polinomio actual
        for(int i=0;i<coef.size();i++){
            //For del tamaño del polinomio dado
            for(int j=0;j<poli.coef.size();j++){
                //Se le suma en la posicion correcta la multiplicacion de los dos terminos
                poli2.coef.set(i+j,poli2.coef.get(i+j)+coef.get(i)*poli.coef.get(j));
            }
        }
        return poli2;
    }

    /**
     * Funcion que resuleve el polinomio con un valor para x
     * @param x
     * @return result
     */
    public Double resolverPoli(Double x){
        double result=0;
        //Por cada coeficiente se le multiplica el valor elevado por el grado correspondiente
        for(int i=0;i<coef.size();i++){
            result+=coef.get(i)*Math.pow(x,i);
        }
        return result;
    }

    /**
     * Devuelve los coeficientes
     * @return coef
     */
    public ArrayList<Double> getCoef() {
        return coef;
    }

    /**
     * Devuelve el grado del polinomio
     * @return El tamaño del array menos 1
     */
    public int getGrado() {
        return coef.size()-1;
    }

    /**
     * Resuelve la ecuacion de segundo grado a partir del polinomio, si es de segundo grado
     * @return Array de  resultados [0,1 o 2]
     */
    public ArrayList<Double> resolve2grado(){
        Double result1,result2;
        ArrayList<Double> resultados = new ArrayList<>();
        //Si es de segundo grado
        if(coef.size()==3){
            //Si lo que hay dentro de la raiz es negativo, no tiene solucion real
            if((Math.pow(coef.get(1),2)-4*coef.get(2)*coef.get(0))<0){
                System.out.println("No tiene solucion real");
                return resultados;
            }
            else{
                //Se calculan los dos resultados
                result1=((-coef.get(1)+Math.sqrt(Math.pow(coef.get(1),2)-4*coef.get(2)*coef.get(0)))/(2*coef.get(2)));
                result2=((-coef.get(1)-Math.sqrt(Math.pow(coef.get(1),2)-4*coef.get(2)*coef.get(0)))/(2*coef.get(2)));
                //Si son iguales solo se devuelve uno
                if(result1==result2){
                    resultados.add(result1);
                }
                //Si no son iguales se devuelven los dos
                else{
                    resultados.add(result1);
                    resultados.add(result2);
                }
                return resultados;
            }

        }
        //Si no es de segundo grado
        else{
            System.out.println("El polinomio no es de segundo grado");
            return resultados;
        }
    }

    /**
     * Funcion para añadir un nuevo termino en el exponente que se queira
     * @param exponente
     * @param termino
     */
    public void nuevoTermino(int exponente, Double termino ){
        //Si el exponente ya tiene termino se le suma
        if(exponente<coef.size()){
            coef.set(exponente,coef.get(exponente)+termino);
        }
        else{
            //Se pone 0 si hay en medio algun grado entre los existentes y el nuevo
            //En el exponente que se pide se pone el termino
            for(int i=coef.size();i<exponente+1;i++){
                if(i==exponente){
                    coef.add(termino);
                }
                else{
                    coef.add(0.0);
                }
            }
        }
    }

    /**
     * Funcion para pasar el coeficiente a un solo string
     * @return EL polinomio escrito
     */
    public String toString(){
        String a="";
        //Para cada termino
        for(int i=coef.size()-1;i>=0;i--){
            //Si es distinto a cero se muestra
            if(coef.get(i)!=0){
                //Si es positivo y no es el primero se le pone un + antes
                if(coef.get(i)>0 && i<coef.size()-1){
                    a=a+" + ";
                }
                //Si es de grado uno no se le pone el grado despues de la x
                if(i==1){
                    a=a+ coef.get(i)+"x ";
                }
                //Si es de grado 0 no se muestra la x
                else if(i==0){
                    a=a+coef.get(i);
                }
                //Si es de grado mayor a 1 se muestra la x y el grado
                else{
                    a=a+coef.get(i)+"x^"+(i)+" ";
                }
            }
        }
        return a;
    }

}
