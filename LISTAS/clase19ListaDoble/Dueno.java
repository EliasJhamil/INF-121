public class Dueno {
    private
    String nombre;
    int nromascotas;

    public 
    Dueno(String a, int b)
    {
        nombre=a;
        nromascotas=b;
    }

    public String getNombre() {
        return nombre;
    }
    public int getNromascotas() {
        return nromascotas;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setNromascotas(int nromascotas) {
        this.nromascotas = nromascotas;
    }

    void mostrar()
    {
        System.out.println(nombre+" >>>> "+nromascotas);

    }
    
}
