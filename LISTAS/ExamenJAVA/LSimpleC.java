public class LSimpleC {
    private
    NodoC p;
    public 
    LSimpleC()
    {
        p=null;
    }

    public NodoC getP() {
        return p;
    }
    public void setP(NodoC p) {
        this.p = p;
    }

    public void adicionar(String a, String b,int c,LSimpleE d) {
        NodoC nue = new NodoC();
        nue.setNombre(a);
        nue.setParalelo(b);
        nue.setIdcurso(c);
        nue.setA(d);
        
        if (getP() == null) {
            setP(nue);
        } else {
            NodoC r = getP();
            while (r.getSig() != null) {
                r = r.getSig();
            }
            r.setSig(nue);
        }
    }
    public void mostrar() {
        NodoC r = getP();
        while (r != null) {
            r.mostrar();
            
            r = r.getSig();
        }
    }

}