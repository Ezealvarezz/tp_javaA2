import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Persona persona1 = new Persona("ezequiel", 22);
        List<Estudiante> estudiant = new ArrayList<>();
        Estudiante estudiante1 = new Estudiante("Leonardo",43,"Psicologia");
        Estudiante estudiante2 = new Estudiante("Renata",22,"psicologia");
        Estudiante estudiante3 = new Estudiante("Analia",40,"programacion");
        estudiant.add(estudiante1);
        estudiant.add(estudiante2);
        estudiant.add(estudiante3);
        System.out.println(persona1);
        for (Estudiante i: estudiant){
            System.out.println(i);
        }
    }
}