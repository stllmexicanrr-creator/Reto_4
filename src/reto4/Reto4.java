/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package reto4;

import java.util.Scanner; // Importa la clase Scanner, que es necesaria para poder leer la entrada del usuario desde la consola.
public class Reto4 { // Declara una clase pública llamada Reto4. En Java, todo el código debe estar dentro de una clase.

    // El método `main` es el punto de entrada de cualquier aplicación Java.
    // Cuando ejecutas este programa, el código dentro de este método es lo primero que se ejecuta.
    public static void main(String[] args) {
        
        // --- 1. Inicialización de datos y herramientas ---
        
        // Declara e inicializa un arreglo de tipo String (cadena de texto).
        // Un arreglo es una estructura de datos que almacena múltiples valores del mismo tipo en una secuencia.
        // En este caso, el arreglo `nombres` almacena 10 nombres predefinidos.
        String[] nombres = {"Cindy","Richi", "Lalo","Manuel","Hector","nathalie","Hector", "jony","Coby","Pepe" };

        // Crea un objeto de la clase Scanner, llamado `sc`, que se usa para leer la entrada del usuario.
        // `System.in` le dice al Scanner que lea desde el teclado (la entrada estándar).
        Scanner sc = new Scanner(System.in);

        // --- 2. Pedir y obtener la entrada del usuario ---

        // Imprime un mensaje en la consola para pedirle al usuario que ingrese un nombre.
        System.out.print("Ingresa el nombre que deseas buscar: ");
        
        // Lee la línea completa de texto que el usuario introduce hasta que presiona "Enter".
        // Lo que el usuario escribe se almacena en la variable `nombreBuscado` de tipo String.
        String nombreBuscado = sc.nextLine();

        // --- 3. Búsqueda y seguimiento ---

        // Declara una variable booleana (verdadero/falso) para llevar un registro de si el nombre fue encontrado.
        // Inicialmente, se establece en `false` porque aún no hemos buscado nada.
        boolean encontrado = false;

        // --- 4. Iterar sobre el arreglo y buscar el nombre ---

        // Inicia un bucle `for` para recorrer cada elemento del arreglo `nombres`.
        // - `int x = 0;`: Inicializa una variable `x` (el índice) en 0, que es la primera posición del arreglo.
        // - `x < nombres.length;`: La condición para que el bucle continúe es que `x` sea menor que la longitud total del arreglo.
        // - `x++`: Incrementa el valor de `x` en 1 en cada iteración, moviéndose al siguiente elemento.
        for (int x = 0; x < nombres.length; x++) {
            
            // `if` es una estructura de control que ejecuta un bloque de código si la condición es verdadera.
            // La condición aquí es: ¿el nombre en la posición actual del arreglo (`nombres[x]`) es igual al nombre que busca el usuario?
            // `equalsIgnoreCase()` es un método de String que compara dos cadenas de texto ignorando las mayúsculas y minúsculas.
            // Esto hace que la búsqueda sea flexible (por ejemplo, "Agapito" es igual a "agapito").
            if (nombres[x].equalsIgnoreCase(nombreBuscado)) {
                
                // Si la condición es verdadera (el nombre se encontró), imprime un mensaje que incluye el nombre
                // y el índice (la posición) donde se encontró.
                System.out.println("El nombre '" + nombreBuscado + "' está dado de alta en el índice " + x + ".");
                
                // Cambia el valor de la variable `encontrado` a `true` para indicar que la búsqueda fue exitosa.
                encontrado = true;
                
                // `break` detiene y sale inmediatamente del bucle `for`. Esto es una optimización,
                // ya que no tiene sentido seguir buscando si ya encontramos el nombre.
                break;
            }
        }

        // --- 5. Reportar el resultado final ---

        // Esta estructura `if` verifica si la variable `encontrado` sigue siendo `false` (debido al `!`, que significa "no").
        // Si `encontrado` nunca se cambió a `true` dentro del bucle, significa que el nombre no fue encontrado.
        if (!encontrado) {
            
            // Si el nombre no se encontró, imprime un mensaje informando al usuario.
            System.out.println(" El nombre '" + nombreBuscado + "' no está dado de alta.");
        }

        // Cierra el objeto `sc` para liberar los recursos del sistema asociados con él.
        // Es una buena práctica cerrar los recursos que ya no se van a usar.
        sc.close();
    }
}