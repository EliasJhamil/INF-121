public class NodoE {
    private
    Estudiante e;
    NodoE sig;
    public
    NodoE() {
        sig=null;
    }

    public Estudiante getE() {
        return e;
    }

    public void setE(Estudiante e) {
        this.e = e;
    }

    public NodoE getSig() {
        return sig;
    }

    public void setSig(NodoE sig) {
        this.sig = sig;
    }
}