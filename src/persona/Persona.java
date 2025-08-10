package persona;

public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombreConstructor, int edadConstructor){
        this.nombre = nombreConstructor;
        this.edad = edadConstructor;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public static Persona obtenerPersonaMayorEdad(Persona p1, Persona p2){
        if(p1.getEdad() >= p2.getEdad()){
            return p1;
        }else{
            return p2;
        }
    }
}
