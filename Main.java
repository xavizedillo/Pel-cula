public class Main {

    public static void main(String[] args) {
        
        Pelicula pelicula1 = new Pelicula();
        pelicula1.nombre = "Interestellar";
        pelicula1.genero = "Ciencia Ficción";
        pelicula1.año = 2014;
        pelicula1.director = "Christopher Nolan";
        pelicula1.duracion = "2 horas con 20 minutos";
        

        Pelicula pelicula2 = new Pelicula();
        pelicula2.nombre = "Flow";
        pelicula2.genero = "Aventura";
        pelicula2.año = 2024;
        pelicula2.director = "Gints Zilbalodis";
        pelicula2.duracion = "1 hora con 20 minutos";

        Pelicula pelicula3 = new Pelicula();
        pelicula3.nombre = "Pearl";
        pelicula3.genero = "Terror";
        pelicula3.año = 2022;
        pelicula3.director = "Ti West";
        pelicula3.duracion = "1 hora con 40 minutos";


        pelicula1.MostrarInfo();
         System.out.println("---------------------------------------");
        pelicula2.MostrarInfo();
         System.out.println("---------------------------------------");
        pelicula3.MostrarInfo();

    }
    
}
