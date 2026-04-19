public class Producto{
    private
    String nombre;
    int precio, cantidad;
    public 
    Producto(String a, int b, int c)
    {
        nombre=a;
        precio=b;
        cantidad=c;
    }
    public int getCantidad() {
        return cantidad;
    }
    public String getNombre() {
        return nombre;
    }
    public int getPrecio() {
        return precio;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPrecio(int precio) {
        this.precio = precio;
    }

    void mostrar()
    {
        System.out.println(nombre+" "+precio+" "+cantidad);
    }
}