import java.util.HashMap;
import java.util.TreeMap;
public class Seccion4 {
    public static void main(String[] args) throws Exception 
    {
        //4.1
        //Manejo de hasmap

        HashMap<Integer, String> usuarios = new HashMap<>();
        
        usuarios.put(1, "Juan");
        usuarios.put(2, "Maria");
        usuarios.put(3, "Pedro");

        System.out.println("--- Usuarios registrados:");
        for(Integer id: usuarios.keySet())
        {
            System.out.println("ID: " + id + ", Nombre: " + usuarios.get(id));
        }

        if(usuarios.containsKey(2))
        {
            String nombre = usuarios.get(2);
            System.out.println("--- Usuario con ID 2: " + nombre);
        }

        usuarios.replace(1, "Juan", "Paula");

        usuarios.remove(3);

        System.out.println("--- Usuarios registrados después de las modificaciones:");
        for(Integer id: usuarios.keySet())
        {
            System.out.println("ID: " + id + ", Nombre: " + usuarios.get(id));
        }

//4.2
        TreeMap<Integer, String> ordenados = new TreeMap<>();

        ordenados.put(3, "Tercero");
        ordenados.put(1, "Primero");
        ordenados.put(2, "Segundo");

        System.out.println("--- Elementos del TreeMap ordenados por clave:");
        for(Integer clave: ordenados.keySet())
        {
            System.out.println("Clave: " + clave + ", Valor: " + ordenados.get(clave));
        }

    }
}
