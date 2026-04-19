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


    public void mostrar() {
        NodoE r = getP();
        while (r != null) {
            r.mostrar();
            r = r.getSig();
        }
    }
    public static void mostrar2(NodoE r)
    {
        if (r!=null) {
            System.out.println(r.getNom());
            mostrar2(r.getSig());
        }
        else
        System.out.println("FIN  DE LA LISTA");
    }
    
    
     

    public void add(String a, String b, String c , int d) {
        NodoE nue = new NodoE();
        nue.setNom(a);
        nue.setPater(b);
        nue.setMater(c);
        nue.setNota(d);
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
    
}
