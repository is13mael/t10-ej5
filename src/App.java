import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Disco> discos = new ArrayList<>();

        int opcion;
        do{
            System.out.println("COLECCIÓN DE DISCOS");
            System.out.println("1. Listar");
            System.out.println("2. Añadir");
            System.out.println("3. Borrar");
            System.out.println("4. Salir");
            System.out.print("Elige una opción");
            opcion = Integer.parseInt(System.console().readLine());

            switch (opcion) {
                case 1:
                    if (discos.isEmpty()) {
                        System.out.println("No hay discos en la colección.");
                    }else{
                        for(Disco d : discos){
                            System.out.println(d);
                        }
                    }
                    break;

                case 2:
                    System.out.print("Titulo: ");
                    String titulo = System.console().readLine();
                    System.out.print("Autor: ");
                    String autor = System.console().readLine();
                    System.out.print("Género: ");
                    String genero = System.console().readLine();
                    System.out.print("Duración (minutos): ");
                    int duracion = Integer.parseInt(System.console().readLine());

                    discos.add(new Disco(titulo, autor, genero, duracion));
                    System.out.println("Disco añadido.");

                    break;

                case 3:
                    System.out.print("Título del disco a borrar: ");
                    String borrar = System.console().readLine();
                    discos.removeIf(d -> d.getTitulo().equalsIgnoreCase(borrar));
                    System.out.println("Disco borrado (si existía).");
                    break;

                default:
                    break;
            }
        }while (opcion != 4); 
    }
}
