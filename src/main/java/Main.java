import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import model.Categoria;
import model.Cursos;
import model.Estudiantes;
import repository.CursosRepository;
import repository.EstudiantesRepository;
import repository.CategoriaRepository;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        CategoriaRepository categoriaRepository = new CategoriaRepository();
        EstudiantesRepository estudiantesRepository = new EstudiantesRepository();
        CursosRepository cursosRepository = new CursosRepository();

        int opcion;
        do {
            System.out.println("\n SISTEMA DE CURSOS ");
            System.out.println("1. Gestionar Categorias");
            System.out.println("2. Gestionar Cursos");
            System.out.println("3. Gestionar Estudiantes");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();
            switch (opcion) {
                case 1:
                    gestionarCategorias(scanner, categoriaRepository);
                    break;
                case 2:
                    gestionarCursos(scanner, cursosRepository);
                    break;
                case 3:
                    gestionarEstudiantes(scanner, estudiantesRepository);
                    break;
                case 0:
                    System.out.println("Saliendo del sistema");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcion != 0);
        scanner.close();
    }

    public static void gestionarCategorias(Scanner scanner, CategoriaRepository categoriaRepository) throws SQLException {
        int opcionCategoria;
        do {
            System.out.println("\n GESTIÓN DE CATEGORÍAS");
            System.out.println("1. Insertar Categorías");
            System.out.println("2. Listar Categoría");
            System.out.println("3. Consultar Categoría por ID");
            System.out.println("4. Eliminar Categoría por ID");
            System.out.println("5. Editar Categoría por ID");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcionCategoria = scanner.nextInt();
            scanner.nextLine();

            switch (opcionCategoria) {
                case 1:
                    System.out.println("Insertando Categoría");
                    System.out.println("Introduzca el Nombre de la Categoría: ");
                    String nombre = scanner.nextLine();
                    System.out.println("Introduzca el Email de la Categoría: ");
                    String email = scanner.nextLine();
                    System.out.println("Introduzca el Estado de la Categoría: ");
                    String Estado = scanner.nextLine();
                    Categoria categoria = new Categoria(nombre, email, Estado);
                    categoriaRepository.InsertarCategoria(categoria);
                    break;
                case 2:
                    System.out.println("Listando Categorías");
                    List<Categoria> lista = categoriaRepository.ListarCategorias();
                    for (int i = 0; i < lista.size(); i++) {
                        System.out.println("ID: " + lista.get(i).getId());
                        System.out.println("Nombre: " + lista.get(i).getNom_categoria());
                        System.out.println("Email: " + lista.get(i).getEmail());
                        System.out.println("Estado: " + lista.get(i).getEstado());
                    }
                    break;
                case 3:
                    System.out.println("Consultando Categoría por ID");
                    Long IDConsultar = scanner.nextLong();
                    categoriaRepository.ConsultarCategoriaPorID(IDConsultar);
                    break;
                case 4:
                    System.out.println("Eliminando Categoría por ID");
                    Long IDEliminar = scanner.nextLong();
                    categoriaRepository.EliminarCategoriaPorID(IDEliminar);
                    break;
                case 5:
                    System.out.println("Editando Categoría por ID");
                    System.out.println("Ingrese el IDConsultar de la Categoría que desea editar: ");
                    Long IDEditar = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Introduzca el nuevo Nombre de la Categoría: ");
                    String nombre2 = scanner.nextLine();
                    System.out.println("Introduzca el nuevo Email de la Categoría: ");
                    String email2 = scanner.nextLine();
                    System.out.println("Introduzca el nuevo Estado de la Categoría: ");
                    String Estado2 = scanner.nextLine();
                    categoriaRepository.EditarCategoriaPorID(IDEditar, nombre2, email2, Estado2);
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcionCategoria != 0);
    }

    public static void gestionarCursos(Scanner scanner, CursosRepository cursosRepository) throws SQLException {
        int opcionCursos;
        do {
            System.out.println("\n GESTIÓN DE CURSOS");
            System.out.println("1. Insertar Cursos");
            System.out.println("2. Listar Cursos");
            System.out.println("3. Consultar Curso por ID");
            System.out.println("4. Eliminar Curso por ID");
            System.out.println("5. Editar Curso por ID");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcionCursos = scanner.nextInt();
            scanner.nextLine();

            switch (opcionCursos) {
                case 1:
                    System.out.println("Insertando Curso");
                    System.out.println("Introduzca el nombre del curso: ");
                    String nombre = scanner.nextLine();
                    System.out.println("Introduzca el ID de la Categoría del Curso: ");
                    Long Categoria = scanner.nextLong();
                    Cursos curso = new Cursos(nombre, Categoria);
                    cursosRepository.InsertarCurso(curso, null);
                    break;
                case 2:
                    System.out.println("Listando Cursos");
                    List<Cursos> lista = cursosRepository.ListarCursos();
                    for (int i = 0; i < lista.size(); i++) {
                        System.out.println("ID: " + lista.get(i).getID_curso());
                        System.out.println("Nombre: " + lista.get(i).getNom_curso());
                        System.out.println("Categoría: " + lista.get(i).getCategoria());
                    }
                    break;
                case 3:
                    System.out.println("Ingresa el ID del Curso que desea consultar: ");
                    Long IDConsultar = scanner.nextLong();
                    scanner.nextLine();
                    cursosRepository.ConsultarCursoPorID(IDConsultar);
                    break;
                case 4:
                    System.out.println("Ingrese el ID del Curso que desea eliminar: ");
                    Long IDEliminar = scanner.nextLong();
                    scanner.nextLine();
                    cursosRepository.EliminarCursoPorID(IDEliminar);
                    break;
                case 5:
                    System.out.println("Ingrese el ID del Curso que desea editar: ");
                    Long IDEditar = scanner.nextLong();
                    System.out.println("Introduzca el nuevo Título del Curso: ");
                    String Nombre2 = scanner.nextLine();
                    System.out.println("Introduzca el nuevo ID de la Categoría del Curso: ");
                    Long Categoria2 = scanner.nextLong();
                    cursosRepository.EditarCursoPorID(IDEditar, Nombre2, Categoria2);
                    ;
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcionCursos != 0);
    }

    public static void gestionarEstudiantes(Scanner scanner, EstudiantesRepository estudiantesRepository) throws Exception {
        int opcionEstudiantes;
        do {
            System.out.println("\n GESTIÓN DE ESTUDIANTES");
            System.out.println("1. Insertar Estudiantes");
            System.out.println("2. Listar Estudiantes");
            System.out.println("3. Consultar Estudiante por ID");
            System.out.println("4. Eliminar Estudiante por ID");
            System.out.println("5. Editar Estudiante por ID");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcionEstudiantes = scanner.nextInt();
            scanner.nextLine();

            switch (opcionEstudiantes) {
                case 1:
                    System.out.println("Insertando Estudiante");
                    System.out.println("Introduzca el nombre del Estudiante: ");
                    String Curso = scanner.nextLine();
                    System.out.println("Introduzca el Email del Estudiante: ");
                    String email = scanner.nextLine();
                    Estudiantes estudiante = new Estudiantes(Curso, email);
                    estudiantesRepository.InsertarEstudiante(estudiante);
                    break;
                case 2:
                    System.out.println("Listando Estudiantes");
                    List<Estudiantes> lista = estudiantesRepository.ListarEstudiantes();
                    for (int i = 0; i < lista.size(); i++) {
                        System.out.println("ID: " + lista.get(i).getID_estudiantes());
                        System.out.println("Curso: " + lista.get(i).getNom_curso());
                        System.out.println("Email: " + lista.get(i).getEmail());
                    }
                    break;
                case 3:
                    System.out.println("Ingresa el ID del Estudiante que desea consultar: ");
                    Long IDConsultar = scanner.nextLong();
                    scanner.nextLine();
                    estudiantesRepository.ConsultarEstudiantePorID(IDConsultar);
                    ;
                    break;
                case 4:
                    System.out.println("Ingrese el ID del Estudiante que desea eliminar: ");
                    Long IDEliminar = scanner.nextLong();
                    scanner.nextLine();
                    estudiantesRepository.EliminarEstudiantePorID(IDEliminar);
                    break;
                case 5:
                    System.out.println("Ingrese el ID del Estudiante que desea editar: ");
                    Long IDEditar = scanner.nextLong();
                    System.out.println("Introduzca el nuevo Curso del Estudiante: ");
                    String Curso2 = scanner.nextLine();
                    System.out.println("Introduzca el nuevo Email del Estudiante: ");
                    String email2 = scanner.nextLine();
                    estudiantesRepository.EditarEstudiantePorID(IDEditar, Curso2, email2);
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcionEstudiantes != 0);
    }
}
