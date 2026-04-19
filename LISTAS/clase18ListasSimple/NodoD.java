public class NodoD{
    private
    String nombre;
    int nromascotas;
    NodoD sig;

    public

    NodoD()
    {
        sig=null;
    }

    public String getNombre() {
        return nombre;
    }
    public int getNromascotas() {
        return nromascotas;
    }
    public NodoD getSig() {
        return sig;
    }
    public void setNombre(String nombro) {
        this.nombre = nombro;
    }
    public void setNromascotas(int nromascotas) {
        this.nromascotas = nromascotas;
    }
    public void setSig(NodoD sig) {
        this.sig = sig;
    }
}