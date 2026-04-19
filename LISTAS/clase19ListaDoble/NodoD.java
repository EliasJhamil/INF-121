public class NodoD {
    private
    Dueno d;
    NodoD ant,sig;

    NodoD()
    {
        ant=sig=null;
    }


    public NodoD getAnt() {
        return ant;
    }
    public Dueno getD() {
        return d;
    }
    public NodoD getSig() {
        return sig;
    }
    public void setAnt(NodoD ant) {
        this.ant = ant;
    }
    public void setD(Dueno d) {
        this.d = d;
    }
    public void setSig(NodoD sig) {
        this.sig = sig;
    }
    
    
}
