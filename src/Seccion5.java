import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Seccion5 {
    public static void main(String[] args) throws Exception 
    {

        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Juan", 33));
        empleados.add(new Empleado("Maria", 40));
        empleados.add(new Empleado("Alma", 53));

//5.1
//orden natural

        System.out.println("--- Empleados antes de ordenar:");
        for(Empleado e: empleados)
        {
            System.out.println("Nombre: " + e.getNombre() + ", Edad: " + e.getEdad());
        }

        //como empleados usa Comparable, sort() sabe que debe usar compareTo
        Collections.sort(empleados); 

        System.out.println("--- Empleados después de ordenar por edad:");
        for(Empleado e: empleados)
        {
            System.out.println(e);
        }

//5.2
//Orden con Comparator

        Collections.sort(empleados, new OrdenarNombre());
        System.out.println("--- Empleados después de ordenar por nombre:");
        for(Empleado e: empleados)
        {
            System.out.println(e);
        }
    }
}
