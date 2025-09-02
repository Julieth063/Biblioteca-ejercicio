public class Libro extends Publicacion {
    private  int numPaginas;

    public Libro (int numPaginas, String autor,String Titulo){
        super(Titulo, autor);
        this.numPaginas = numPaginas;
    }
    @Override
    public void MostrarFicha()
    {super.MostrarFicha();
        System.out.println( "el numero de paginas es" + numPaginas);
    }
}
