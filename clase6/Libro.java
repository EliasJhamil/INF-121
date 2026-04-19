public class Libro{
    private 
    String titulo,autor;
    int nropaginas;
    public
    Libro(String a, String b, int c)
    {
        titulo=a;
        autor=b;
        nropaginas=c;
    }

    String gettitulo()
    {
        return titulo;
    }
    String getautor()
    {
        return autor;
    }
    int getnumpaginas()
    {
        return nropaginas;
    }

    void settitulo(String a)
    {
        titulo=a;
    }
    void setautor(String a)
    {
        autor=a;
    }
    void setnropaginas(int a)
    {
        nropaginas=a;
    }

    public void mostrar() {
        System.out.println("<< "+titulo+" "+autor+" "+nropaginas+" >>");
    }

}