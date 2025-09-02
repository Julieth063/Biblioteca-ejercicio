public class Publicacion {
    protected String Titulo;
    protected String autor;

    public Publicacion(String Titulo, String autor) {
        this.Titulo = Titulo;
        this.autor = autor;
    }
 
    public void MostrarFicha(){

        publicacion Libro = new Publicacion (Titulo:"1984", Autor:"George Orwell");
        System.out.println("El titulo del libro es "+ Libro.titulo + "escrito pot:" + Libro.autor);
    }
    
    }
