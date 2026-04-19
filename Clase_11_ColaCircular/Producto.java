public class Producto {
    private
    String nombre;
    String unidad;
    int precio,stock;

    Producto(String a, String b, int c, int d)
    {
        nombre=a;
        unidad=b;
        precio=c;
        stock=d;
    }

    public String getNombre() {
        return nombre;
    }
    public int getPrecio() {
        return precio;
    }
    public int getStock() {
        return stock;
    }
    public String getUnidad() {
        return unidad;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPrecio(int precio) {
        this.precio = precio;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public void print()
    {
        System.out.println(nombre+" "+unidad+" "+precio+" "+stock);
    }
    
}
