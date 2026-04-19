public class NodoOP {
    private
    Practica a;
    NodoOP izq,der;
    public
    NodoOP()
    {
        izq=der=null;
    }


    public Practica getA() {
        return a;
    }
    public NodoOP getDer() {
        return der;
    }
    public NodoOP getIzq() {
        return izq;
    }
    public void setA(Practica a) {
        this.a = a;
    }
    public void setDer(NodoOP der) {
        this.der = der;
    }
    public void setIzq(NodoOP izq) {
        this.izq = izq;
    }
    void mostrar()
    {
        a.mostra();
    }
   
}

