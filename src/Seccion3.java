import java.util.ArrayDeque;
import java.util.HashSet;
public class Seccion3 {
    public static void main(String[] args) throws Exception 
    {
        //3.1
        //hashset es una estructura que permite almacenar datos sin repetir y sin un orden específico
        
        HashSet<Integer> numeros = new HashSet<>();
        numeros.add(1);
        numeros.add(1);
        numeros.add(1);

        System.out.println("--- Verificación de cantidad de elementos: " + numeros.size());

        numeros.add(2);
        numeros.add(3);
        numeros.add(4);

        System.out.println("--- Elementos del HashSet:");
        for(Integer n: numeros)
        {
            System.out.println(n);
        }

        if(numeros.contains(2)) numeros.remove(2);

        System.out.println("--- Elementos del HashSet:");
        for(Integer n: numeros)
        {
            System.out.println(n);
        }

        //3.2
        //colas de doble extremo con arrayDeque

        ArrayDeque<Integer> cola = new ArrayDeque<>();
        
        cola.add(1);

        cola.addFirst(2);
        cola.addLast(3);

        System.out.println("--- Elementos de la cola:");
        for(Integer n: cola)
        {
            System.out.println(n);
        }

        cola.removeFirst();
        cola.removeLast();

        System.out.println("--- Elementos de la cola después de eliminar el primero y el último:");
        for(Integer n: cola)
        {
            System.out.println(n);
        }
    }
    
}
