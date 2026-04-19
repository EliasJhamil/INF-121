public class LSimpleP {
    private
    NodoP p;
    public
    LSimpleP()
    {
        p=null;
    }
    public NodoP getP() {
        return p;
    }
    public void setP(NodoP p) {
        this.p = p;
    }
    //falta las clases de meter y mostrar

    public void show() {
        NodoP r = getP();
        while (r != null) {
            r.mostrar();
            r = r.getSig();
        }
    }
    /*public void adicion(int a,String b,String c, String d){
        NodoP nue = new NodoP();
        nue.setCi(a);
        nue.setNom(b);
        nue.setTipo(c);
        nue.setTipo(d);
    
        if (getP()==null) {
            setP(nue);
        }else{
            NodoP r = getP();
            while(r.getSig() != null){
                r=r.getSig();
            }
            r.setSig(nue);
        }
    }*/

    /*public void adiFinal(int a, String b, String c, String d) {
        NodoP nue = new NodoP();
        nue.setCi(a);
        nue.setNom(b);
        nue.setTipo(c);
        nue.setUni(d);
        if (getP() == null) {
            setP(nue);
        } else {
            NodoP z = getP();
            while (z.getSig() != null) {
                z = z.getSig();
            }
            z.setSig(nue);
        }
    }*/

    public void add(int a, String b, String c, String d) {
        NodoP nue = new NodoP();
        nue.setCi(a);
        nue.setNom(b);
        nue.setTipo(c);
        nue.setUni(d);
        if (getP() == null) {
            setP(nue);
        } else {
            NodoP r = getP();
            while (r.getSig() != null) {
                r = r.getSig();
            }
            r.setSig(nue);
        }
    }
}  
