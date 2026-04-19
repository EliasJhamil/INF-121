public class LSimpleP {
    NodoP p;
    LSimpleP sig;
    public 
    LSimpleP()
    {
        sig=null;
    }
    public NodoP getP() {
        return p;
    }
    public LSimpleP getSig() {
        return sig;
    }
    public void setP(NodoP p) {
        this.p = p;
    }
    public void setSig(LSimpleP sig) {
        this.sig = sig;
    }

    public void adicion(String a, int b){
        NodoP nue= new NodoP();
        nue.setNombre(a);
        nue.setEdad(b);
        if(getP()==null)
        {
            setP(nue);
        }
        else
        {
            NodoP r=getP();
            while (r.getSig()!=null) 
                r=r.getSig();
            r.setSig(nue);
        }
    }

    public void mostrar()
    {
        NodoP r=getP();
        while (r!=null) {
            System.out.println(r.getNombre()+" "+r.getEdad());
            r=r.getSig();
            
        }
    }
    
}
