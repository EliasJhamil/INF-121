public class NodoD{
    private 
    int ci;
    String nombre;
    NodoD sig;
    NodoM enl;
    public
    NodoD()
    {
        sig=null;
        enl=null;
    }

    public int getCi() {
        return ci;
    }
    public NodoM getEnl() {
        return enl;
    }
    public NodoD getSig() {
        return sig;
    }

    public void setCi(int ci) {
        this.ci = ci;
    }
    public void setEnl(NodoM enl) {
        this.enl = enl;
    }
    public void setSig(NodoD sig) {
        this.sig = sig;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}