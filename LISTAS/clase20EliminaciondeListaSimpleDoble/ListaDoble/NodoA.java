

public class NodoA {
    private
    Asignacion c;
    NodoA ant,sig;


    public

    NodoA()
    {
        ant=sig=null;
    }

    public NodoA getAnt() {
        return ant;
    }
    public Asignacion getC() {
        return c;
    }
    public NodoA getSig() {
        return sig;
    }
    public void setAnt(NodoA ant) {
        this.ant = ant;
    }
    public void setC(Asignacion c) {
        this.c = c;
    }
    public void setSig(NodoA sig) {
        this.sig = sig;
    }
    
}
