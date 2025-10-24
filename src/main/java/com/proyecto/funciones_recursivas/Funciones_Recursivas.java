package com.proyecto.funciones_recursivas;

import java.io.File;


/**
 *
 * @author Equipo-1
 */
public class Funciones_Recursivas {

    public static void main(String[] args) {
//        int[] arreglo = {10,5,15};
//        int suma = sumaRe(arreglo, 0);
//        System.out.println(suma);
        
//        int[] arr = {13, 3, 2, 5, 3, 7, 8 , 3};
//        int num = 3;
//        int con = buscarRe(arr, 0, num);
//        System.out.println(con);

//        File arc = new File(""); //Ruta de la carpeta que se revisara
//        explorar(arc, " ");

//        String palabra = revertir("hola");
//        System.out.println(palabra);
        
//        System.out.println(palindromo(12321));
        
    }
    
    public static int sumaRe(int[]  ar, int i) {
        //Caso base en caso de que el array este vacio o este fuera de los indices
        if (i == ar.length) {
            return 0;
        }
        
        //Se suma el numero que se encuentre en el indice dado mas el del indice extra
        return ar[i] + sumaRe(ar, i+1);
    }
    
    public static int buscarRe(int[] ar, int i, int num) {
        int oc = 0;
        
        //Caso en base que el array este vacio o que el indice este fuera del array
        if (i == ar.length) {
            return 0;
        }
        //Si encuentra que el numero dado es igual al numero en el indice i del array, se suma a la variable local
        if (ar[i] == num) {
            oc+=1;
        }
        
        //La variable local mas la funcion
        return oc + buscarRe(ar, i+1, num);
    }
    
    public static void explorar(File carpeta, String indent) {
        //Caso en que la carpeta no exista
        if (!carpeta.exists()) {
            System.out.println("El directorio no existe.");
            return;
        }

        
        System.out.println(indent + carpeta.getName());
        //Caso base en caso de que el archivo sea un archivo y no una carpeta
        if (carpeta.isFile()) {
            return; 
        }
        
        //Guarda los archivos dentro de la carpeta en un array y explora cada elemento de la carpeta, y se llama la misma funcion para cada archivo en la carpeta
        File[] elementos = carpeta.listFiles();
        if (elementos != null) {
            for (File elem : elementos) {
                explorar(elem, indent + "  ");
            }
        }
        
    }
    
    public static String revertir(String palabra) {
        //Caso base en caso de que la palabra sea 1 letra o ninguna se regresa tal cual la palabra
        if (palabra.length() <= 1) {
            return palabra;
        }
        
        //Se regresa la ultima letra mas la funcion con la palabra pero sin la ultrima letra
        return palabra.charAt(palabra.length()-1) + revertir(palabra.substring(0, palabra.length()-1));
    }
    
    public static boolean palindromo(int num) {
        String numero = String.valueOf(num);
        //Caso base en caso de que tenga 1 digito o ninguno
        if (numero.length() <= 1) {
            return true;
        }
        
        //Si el numero tiene 2 digitos y son iguales devuelve true
        if (numero.length() == 2 && numero.charAt(0) == numero.charAt(1) ) {
            return true;
        }
        
        //Si el numero de las puntas no son iguales devuelve false
        if ( numero.charAt(0) != numero.charAt( numero.length()-1 ) ) {
             return false;
        }
        
        //Te retorna el resultado de la palabra sin el primer y ultimo digito
        return palindromo( Integer.parseInt(numero.substring(1, numero.length()-1 ) ) );
    }
    
}
