public class Empleado implements Comparable<Empleado> {
    private String nombre;
    private int edad;

    public Empleado(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }


    //compareTo devuelve num negativo si this es menos que otro, cero si son iguales y positivo si this es mayor que otro
    @Override
    public int compareTo(Empleado otro) {
        //Para ordenar por edad
        return Integer.compare(this.edad, otro.edad);
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Edad: " + edad;
    }
}