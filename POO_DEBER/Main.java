import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opc;

        List<Pelicula> peliculas=new ArrayList<>();
        Set<Pelicula> peliculasSet = new HashSet<>();
        Map<String, List<Pelicula>> mapaPeliculas= new HashMap<>();
        TreeSet<Pelicula> peliculasTree = new TreeSet<>(Comparator.comparing(Pelicula::getNombre));
        do{
            System.out.println("=== MENU ====");
            System.out.println("1. Agregar");
            System.out.println("2. Buscar");
            System.out.println("3. Mostrar");
            System.out.println("4. Mostrar por genero");
            System.out.println("5. Mostrar por duracion");
            System.out.println("6. Mostrar por orden alfabetico");
            System.out.println("7. Salir");
            System.out.println("Opcion: ");
            opc=sc.nextInt();
            sc.nextLine();

            if (opc==1){
                System.out.println("------------------------------------------");
                System.out.println("Nombre: ");
                String nombre = sc.nextLine();
                System.out.println("Director: ");
                String director=sc.nextLine();
                System.out.println("Genero: ");
                String genero=sc.nextLine();
                System.out.println("Duracion: ");
                int duracion=sc.nextInt();
                sc.nextLine();
                System.out.println("Anio de estreno: ");
                int anio=sc.nextInt();
                sc.nextLine();
                System.out.println("Rating: ");
                double rating=sc.nextDouble();
                sc.nextLine();
                Pelicula p=new Pelicula(nombre, director, genero, duracion, anio, rating);
                if (peliculasSet.add(p)){
                    peliculas.add(p);
                    peliculasTree.add(p);
                    mapaPeliculas.putIfAbsent(
                            p.getGenero(),
                            new ArrayList<>()
                    );
                    mapaPeliculas.get(p.getGenero()).add(p);
                }else {
                    System.out.println("La pelicula ya existe");
                }
                System.out.println("------------------------------------------");
            } else if (opc==2) {
                System.out.println("------------------------------------------");
                System.out.println("Ingrese el nombre: ");
                String nombreBuscar=sc.nextLine();
                Pelicula.buscarPelicula(peliculas,nombreBuscar);
                System.out.println("------------------------------------------");
            } else if (opc==3) {
                System.out.println("------------------------------------------");
                for (Pelicula p:peliculas){
                    System.out.println(p);
                }
                System.out.println("------------------------------------------");
            } else if (opc==4) {
                System.out.println("------------------------------------------");
                Pelicula.recorrerGeneros(mapaPeliculas);
                System.out.println("------------------------------------------");
            } else if (opc==5) {
                System.out.println("------------------------------------------");
                peliculas.sort(Comparator.comparingInt(Pelicula::getDuracion));
                for(Pelicula p : peliculas){
                    System.out.println(p);
                }
                System.out.println("------------------------------------------");
            } else if (opc==6) {
                System.out.println("------------------------------------------");
                for(Pelicula p:peliculasTree){
                    System.out.println(p);
                }
                System.out.println("------------------------------------------");
            } else if (opc==7) {
                System.out.println("------------------------------------------");
                System.out.println("Saliendo del programa....");
                System.out.println("------------------------------------------");
            } else {
                System.out.println("------------------------------------------");
                System.out.println("Opcion invalida");
                System.out.println("------------------------------------------");
            }
        }while (opc !=7);
    }
}
