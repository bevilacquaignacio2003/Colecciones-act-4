import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<String, Curso> cursos = new HashMap<>();

        cursos.put("C001", new Curso("Matemática", "Ana Pérez"));
        cursos.put("C002", new Curso("Historia", "Juan Gómez"));
        cursos.put("C003", new Curso("Física", "Luis Martínez"));

        Curso cursoRecuperado = cursos.get("C002");
        System.out.println("Curso recuperado: " + cursoRecuperado);

        System.out.println("\nTodos los cursos del Map:");

        for (Map.Entry<String, Curso> entry : cursos.entrySet()) {
            System.out.println("Código: " + entry.getKey() + " -> " + entry.getValue());
        }
    }
}
