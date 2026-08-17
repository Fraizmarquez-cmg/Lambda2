import java.util.ArrayList;
import java.util.Comparator;
import java.util.Optional;

public class Main {

    // Clase Empleado
    static class Empleado {
        private int id;
        private String nombre;
        private String departamento;
        private double salario;

        public Empleado(int id, String nombre, String departamento, double salario) {
            this.id = id;
            this.nombre = nombre;
            this.departamento = departamento;
            this.salario = salario;
        }

        public int getId() { return id; }
        public String getNombre() { return nombre; }
        public String getDepartamento() { return departamento; }
        public double getSalario() { return salario; }

        @Override
        public String toString() {
            return id + " | " + nombre + " | " + departamento + " | $" + salario;
        }
    }

    public static void main(String[] args) {

        ArrayList<Empleado> empleados = new ArrayList<>();

        empleados.add(new Empleado(1, "Ana", "Sistemas", 1200));
        empleados.add(new Empleado(2, "Carlos", "Ventas", 950));
        empleados.add(new Empleado(3, "María", "Sistemas", 1500));
        empleados.add(new Empleado(4, "Pedro", "Marketing", 1100));
        empleados.add(new Empleado(5, "Luis", "Sistemas", 1800));

        // ==============================
        // ACTIVIDAD 1
        // Recorrer la colección
        // ==============================
        System.out.println("\\n===== ACTIVIDAD 1 =====");
        System.out.println("Lista completa de empleados:");

        empleados.forEach(System.out::println);

        // ==============================
        // ACTIVIDAD 2
        // Ordenar por salario
        // ==============================
        System.out.println("\\n===== ACTIVIDAD 2 =====");
        System.out.println("Empleados ordenados por salario:");

        empleados.stream()
                .sorted(Comparator.comparingDouble(Empleado::getSalario))
                .forEach(System.out::println);

        // ==============================
        // ACTIVIDAD 3
        // Buscar salario mayor a 1200
        // ==============================
        System.out.println("\\n===== ACTIVIDAD 3 =====");
        System.out.println("Salario mayor a $1200:");

        empleados.stream()
                .filter(e -> e.getSalario() > 1200)
                .forEach(System.out::println);

        // ==============================
        // ACTIVIDAD 4
        // Buscar empleado específico
        // ==============================
        System.out.println("\\n===== ACTIVIDAD 4 =====");
        System.out.println("Buscar a María:");

        Optional<Empleado> resultado = empleados.stream()
                .filter(e -> e.getNombre().equals("María"))
                .findFirst();

        if (resultado.isPresent()) {
            System.out.println("Empleado encontrado:");
            System.out.println(resultado.get());
        } else {
            System.out.println("Empleado no encontrado.");
        }

        // ==============================
        // ACTIVIDAD 5
        // Búsqueda combinada
        // ==============================
        System.out.println("\\n===== ACTIVIDAD 5 =====");
        System.out.println("Sistemas + salario mayor a $1300:");

        empleados.stream()
                .filter(e -> e.getDepartamento().equals("Sistemas")
                        && e.getSalario() > 1300)
                .forEach(System.out::println);

        // ==============================
        // EJERCICIO EXTRA
        // Promedio de salarios
        // ==============================
        System.out.println("\\n===== EXTRA =====");

        double promedio = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0);

        System.out.println("Promedio de salarios: $" + promedio);

        // ==============================
        // EJERCICIO EXTRA
        // Empleado con mayor salario
        // ==============================
        Optional<Empleado> mejorPagado = empleados.stream()
                .max(Comparator.comparingDouble(Empleado::getSalario));

        mejorPagado.ifPresent(e ->
                System.out.println("Mejor pagado: " + e));

    }
}