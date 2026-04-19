public class NodoP {
    private
    Partido c;
    NodoE1 ant,sig;
    NodoE2 enl;

    public
    NodoP()
    {
        ant=null;
        sig=null;
        enl=null;
    }
    public NodoE1 getAnt() {
        return ant;
    }
    public Partido getC() {
        return c;
    }
    public NodoE2 getEnl() {
        return enl;
    }
    public NodoE1 getSig() {
        return sig;
    }
    public void setAnt(NodoE1 ant) {
        this.ant = ant;
    }
    public void setC(Partido c) {
        this.c = c;
    }
    public void setEnl(NodoE2 enl) {
        this.enl = enl;
    }
    public void setSig(NodoE1 sig) {
        this.sig = sig;
    }
}
