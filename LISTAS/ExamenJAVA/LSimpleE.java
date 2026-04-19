public class LSimpleE {
    private
    NodoE p;
    public 
    LSimpleE()
    {
        p=null;
    }
    public NodoE getP() {
        return p;
    }
    public void setP(NodoE p) {
        this.p = p;
    }



    public void adicionar(String a, String b, String c, int d) {
        NodoE nue = new NodoE();
        nue.setNombre(a);
        nue.setPaterno(b);
        nue.setMaterno(c);
        nue.setCiest(d);
        
        if (getP() == null) {
            setP(nue);
        } else {
            NodoE r = getP();
            while (r.getSig() != null) {
                r = r.getSig();
            }
            r.setSig(nue);
        }
    }
    public void mostrar() {
        NodoE r = getP();
        while (r != null) {
            r.mostrar();
            r = r.getSig();
        }
    }
    
}
