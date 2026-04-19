public class Producto{
    private
    String nombre, tipo, unidadmed;
    int precio;
    public
    Producto()
    {
        nombre="potato";
        tipo="Tuberculo";
        unidadmed="Arroba";
        precio=40;
    
    }
    Producto(String a, String b, String c, int d)
    {
        nombre=a;
        tipo=b;
        unidadmed=c;
        precio=d;

    }
    void print()
    {
        System.out.println(nombre+tipo+unidadmed+precio);
    }
    String getnombre()
    {
        return nombre;
    }
    String getTipo()
    {
        return tipo;
    }


}