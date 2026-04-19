public class NodoP {
    private 
    Pronostico a;
    NodoP izq,der;

    public 

    NodoP()
    {
        izq=der=null;
    }

    public Pronostico getA() {
        return a;
    }
    public NodoP getDer() {
        return der;
    }
    public NodoP getIzq() {
        return izq;
    }
    public void setA(Pronostico a) {
        this.a = a;
    }
    public void setDer(NodoP der) {
        this.der = der;
    }
    public void setIzq(NodoP izq) {
        this.izq = izq;
    }
}
