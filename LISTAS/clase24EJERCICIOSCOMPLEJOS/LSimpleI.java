public class LSimpleI {
    private
    NodoI p;
    public
    LSimpleI()
    {
        p=null;
    }
    public NodoI getP() {
        return p;
    }
    public void setP(NodoI p) {
        this.p = p;
    }
    //falta las clases de meter y mostrar
    public void add(int a, String b) {
        NodoI nue = new NodoI();
        nue.setCi(a);
        nue.setAsistio(b);
        
        if (getP() == null) {
            setP(nue);
        } else {
            NodoI r = getP();
            while (r.getSig() != null) {
                r = r.getSig();
            }
            r.setSig(nue);
        }
    }
    public void show() {
        NodoI r = getP();
        while (r != null) {
            r.mostrar();
            r = r.getSig();
        }
    }
}
