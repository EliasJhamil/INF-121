public class NodoMu {
    private 
    Museo mu;
    NodoMu sig;

    public

    NodoMu()
    {
        sig=null;
    }

    public Museo getMu() {
        return mu;
    }

    public NodoMu getSig() {
        return sig;
    }

    public void setMu(Museo m) {
        this.mu = m;
    }

    public void setSig(NodoMu sig) {
        this.sig = sig;
    }

    
    
}
