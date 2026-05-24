import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class Pelicula {
    private String nombre, director, genero;
    private int duracion, anioEstreno;
    private double rating;


    public Pelicula(String nombre, String director, String genero, int duracion, int anioEstreno, double rating) {
        this.nombre = nombre;
        this.director=director;
        this.genero=genero;
        this.duracion=duracion;
        this.anioEstreno=anioEstreno;
        this.rating=rating;
    }

    @Override
    public String toString() {
        return "Nombre= " + nombre +" / director= " + director + " / genero= " + genero +
                " / duracion= " + duracion + " / anioEstreno= " + anioEstreno +
                " / rating= " + rating;
    }
    public String getNombre() {
        return nombre;
    }
    public String getGenero(){
        return genero;
    }

    public int getDuracion() {
        return duracion;
    }

    public static void buscarPelicula(List<Pelicula>peliculas, String nombre){
        boolean encontrada=false;
        for (Pelicula p:peliculas){
            if (p.getNombre().equalsIgnoreCase(nombre)){
                System.out.println(p);
                encontrada=true;
                break;
            }
        }
        if (!encontrada){
            System.out.println("Pelicula no encontrada");
        }
    }
    @Override
    public int hashCode() {
        return nombre.toLowerCase().hashCode();
    }
    @Override
    public boolean equals(Object obj) {
        Pelicula p = (Pelicula) obj;
        return this.nombre.equalsIgnoreCase(p.nombre);
    }
    public static void recorrerGeneros(Map<String, List<Pelicula>> mapa){
        for(String g:mapa.keySet()){
            System.out.println("Genero: "+g);
            for(Pelicula n:mapa.get(g)){
                System.out.println(n);
            }
        }
    }
}
