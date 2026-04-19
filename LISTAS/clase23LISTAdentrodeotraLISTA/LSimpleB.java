public class LSimpleB {
    
    private NodoB p;
    
    public LSimpleB() {
        p = null;
    }
    
    public void adiFinal(int a, String b, LSimpleP c) {
        NodoB nue = new NodoB();
        nue.setPlaca(a);
        nue.setMarca(b);
        nue.setA(c);
        if (getP() == null) {
            setP(nue);
        } else {
            NodoB z = getP();
            while (z.getSig() != null) {
                z = z.getSig();
            }
            z.setSig(nue);
        }
    }
    
    public void mostrar() {
        NodoB z = getP();
        while (z != null) {
            z.mostrar();
            z = z.getSig();
        }
    }
    
    public NodoB getP() {
        return p;
    }
    
    public void setP(NodoB p) {
        this.p = p;
    }
}