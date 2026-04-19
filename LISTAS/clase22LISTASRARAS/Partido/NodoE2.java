public class NodoE2 {
    private
    Equipo b;
    NodoP enlP;

    NodoE2()
    {
        enlP=null;
    }

    public Equipo getB() {
        return b;
    }
    public NodoP getEnlP() {
        return enlP;
    }
    public void setB(Equipo b) {
        this.b = b;
    }
    public void setEnlP(NodoP enlP) {
        this.enlP = enlP;
    }
    
}
