public class Mascota{
    private
    String Nombre, Tipo;
    int Edad;

    public

    Mascota()
    {

    }
    Mascota(String a, String b,int c)
    {
        Nombre=a;
        Tipo=b;
        Edad=c;
    }

    public void setEdad(int edad) {
        this.Edad = edad;
    }public void setNombre(String nombre) {
        Nombre = nombre;
    }public void setTipo(String tipo) {
        Tipo = tipo;
    }
    public int getEdad() {
        return Edad;
    }public String getNombre() {
        return Nombre;
    }public String getTipo() {
        return Tipo;
    }

    void print()
    {
        System.out.println("["+Nombre+" "+Tipo+" "+Edad+"]");
    }
    
}