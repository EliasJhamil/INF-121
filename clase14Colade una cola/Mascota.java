public class Mascota{
    private 
    String nombre, tipo;
    int edad;
    public 
    Mascota(String a, String b, int c)
    {
        nombre=a;
        tipo = b;
        edad=c;
    }
    public int getEdad() {
        return edad;
    }
    
    public String getNombre() {
        return nombre;
    }
    public String getTipo() {
        return tipo;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    

    void mostrar()
    {
        System.out.println(nombre+" "+tipo+" "+edad);
    }
}