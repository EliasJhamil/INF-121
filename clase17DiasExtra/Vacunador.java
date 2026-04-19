public class Vacunador {
    private
    String fecha,nombre;

    Vacunador(String a, String b)
    {
        fecha=a;
        nombre=b;
    }
    public String getFecha() {
        return fecha;
    }
    public String getNombre() {
        return nombre;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    void mostrar()
    {
        System.out.println(fecha+" "+nombre);

    }
    
}
