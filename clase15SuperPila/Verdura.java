public class Verdura {
    private
    String nombre,tipo;
    int precio;
    public
    Verdura(String a, String b, int c)
    {
        nombre=a;
        tipo=b;
        precio=c;
    }
    public String getNombre() {
        return nombre;
    }
    public int getPrecio() {
        return precio;
    }
    public String getTipo() {
        return tipo;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPrecio(int precio) {
        this.precio = precio;
    }
    void mostrarv()
    {
        System.out.println(nombre+" "+tipo+" "+precio);
    }
    
}
