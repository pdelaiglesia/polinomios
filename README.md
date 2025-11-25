# Operaciones con Polinomios en Java

Proyecto en Java que permite **crear, modificar y operar polinomios** de forma interactiva.  
El usuario puede introducir coeficientes, añadir nuevos términos y realizar operaciones algebraicas como:

- Suma  
- Resta  
- Multiplicación  
- Evaluación del polinomio en un valor dado  
- Resolución de ecuaciones de segundo grado (si aplica)

Este proyecto forma parte de una práctica de programación en Java (2023).

---

## Características del programa

### Creación de polinomios
El usuario puede:

- Introducir el grado del polinomio  
- Añadir coeficientes  
- Insertar nuevos términos en cualquier grado  

### Operaciones disponibles
Se implementan:

- `poli.suma(poli2)`  
- `poli.resta(poli2)`  
- `poli.multiplicacion(poli2)`

Todas devuelven un nuevo polinomio resultado de la operación.

### Evaluación
Permite resolver un polinomio a partir de un valor de X:

```java
poli.resolverPoli( x )

