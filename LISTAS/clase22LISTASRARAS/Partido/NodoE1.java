public class NodoE1 {

    private
    Equipo a;
    NodoP sig;
    NodoE2 enl;

    public 
    NodoE1()
    {
        sig=null;
        enl=null;
    }

    public Equipo getA() {
        return a;
    }
    public NodoE2 getEnl() {
        return enl;
    }
    public NodoP getSig() {
        return sig;
    }
    public void setA(Equipo a) {
        this.a = a;
    }
    public void setEnl(NodoE2 enl) {
        this.enl = enl;
    }
    public void setSig(NodoP sig) {
        this.sig = sig;
    }
    
}
