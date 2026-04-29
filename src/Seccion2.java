import java.util.ArrayList;
import java.util.List;

public class Seccion2 {
    public static void main(String[] args) throws Exception 
    {
        //2.1

        ArrayList<String> strings = new ArrayList<>();

        //metodo add para agregar 3 elementos

        strings.add("Hola ");
        strings.add("como ");
        strings.add("estas?");

        System.out.println("Elementos del ArrayList:");
        for(String s:strings)
        {
            System.out.println(s);
        }

        //metodo set para actualizar un elemento

        strings.set( 0, "Chau");

        System.out.println("Elementos del ArrayList después de actualizar:");
        for(String s:strings)
        {
            System.out.println(s);
        }

        //metodo get

        String elemento = strings.get(0);
        System.out.println("Elemento en el primer índice: " + elemento);

        //metodo remove

        String ultimo = strings.get(strings.size() - 1);
        strings.remove(ultimo);
        System.out.println("Elementos del ArrayList después de eliminar el último elemento:");
        for(String s:strings)
        {
            System.out.println(s);
        }

        //2.2
        //metodo List.of() para crear lista inmutable 
        List<String> listaInmutable = List.of("Hola", "Mundo", "Java");

        System.out.println("Elementos de la lista inmutable:");
        for(String s:listaInmutable)        {
            System.out.println(s);
        }

        //intentar modificar
        try {
            listaInmutable.set(0, "Chau");
        } catch (UnsupportedOperationException e) {
            System.out.println("No se puede modificar la lista inmutable: " + e.getMessage());
        }
        //pasar la lista a un constructor de linkedlist
        List<String> linkedList = new java.util.LinkedList<>(listaInmutable);

        //insertar en el medio yua que es doblemente enlazada
        linkedList.add(1, "Nuevo Elemento");

        System.out.println("Elementos de la LinkedList después de insertar un nuevo elemento:");
        for(String s:linkedList)        {
            System.out.println(s);
        }
        

    }   
}

