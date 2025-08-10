import persona.Persona;

public class Main {
    public static void main(String[] args) {
        Persona persona1 = new Persona("Jorge", 30);
        Persona persona2 = new Persona("Jose",42);

        Persona personaMayor = Persona.obtenerPersonaMayorEdad(persona1, persona2);
        System.out.println("La persona mayor es "+ personaMayor.getNombre() +
                           " cuya edad es "+ personaMayor.getEdad());
    }
}