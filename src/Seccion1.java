import java.util.Arrays;

public class Seccion1 {
    public static void main(String[] args) throws Exception 
    {
        // SECCION 1
        // 1.1
        System.out.println("------- 1.1---------");

        int[] numEnteros = new int[5];

        int i;
        for (i= 0; i < numEnteros.length ; i++)
        {
            numEnteros[i] = i;
        }

        //muestra el array antes de modificarlo
        for(int n:numEnteros)
        {
            System.out.println(n);
        }

        //actualiza el valor del tercer elemento,  luego recuperar el ultimo elemento utilizando length

        numEnteros[3] = 7;

        int ultimoIndice = numEnteros.length -  1;

        System.out.println("El ultimo elemento del array es: " + numEnteros[ultimoIndice]);
        
        //1.2

        System.out.println("------- 1.2---------");
        String[] nombres = new String[]{"Juan", "Maria", "Pedro", "Ana", "Luis"};

        System.out.println("---Nombres sin ordenar:");
        for(String nombre:nombres)
        {
            System.out.println(nombre);
        }

        Arrays.sort(nombres);

        System.out.println("---Nombres ordenados:");
        for(String nombre:nombres)
        {
            System.out.println(nombre);
        }

        //buscar
        String nombreBuscado = "Pedro";
        int indice = Arrays.binarySearch(nombres, nombreBuscado);
        if (indice >= 0) {
            System.out.println("El nombre " + nombreBuscado + " se encuentra en el índice " + indice);
        } else {
            System.out.println("El nombre " + nombreBuscado + " no se encuentra en el array");
        }

    }
}
