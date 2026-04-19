public class Vendedor{
    private
    String nombre, apellido;
    public
    Vendedor()
    {
        nombre="Juzman ";
        apellido= "Mamani Castillo";
    }
    Vendedor(String a, String b)
    {
        nombre=a;
        apellido=b;
    }
    void print()
    {
        System.out.println(nombre+apellido);
    }
    public String getNombre() {
        return nombre;
    }
    

}