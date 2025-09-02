public class Publicacion {
    protected String Titulo;
    protected String autor;

    public Publicacion(String Titulo, String autor) {
        this.Titulo = Titulo;
        this.autor = autor;
    }
 
    public void MostrarFicha(){

        Publicacion Libro = new Publicacion ("1984", "George Orwell");
        System.out.println("El titulo del libro es "+ Libro.Titulo + "escrito pot:" + Libro.autor);
    }
    
    }
