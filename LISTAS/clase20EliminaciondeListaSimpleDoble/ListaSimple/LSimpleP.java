public class LSimpleP {
    private NodoP p;
    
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

    public void adicion(int a, String b)
    {
        NodoP nue=new NodoP();
        nue.setNroproyecyo(a);
        nue.setTitulo(b);
        if(getP()==null)
            setP(nue);
        else{
            NodoP r=getP();
            while(r.getSig()!=null)
                r=r.getSig();
            r.setSig(nue);
        }
    }

    public void mostrar()
    {
        NodoP r=getP();
            while(r!=null){
                System.out.println(r.getNroproyecyo()+" "+r.getTitulo());
                r=r.getSig();
            }
    }
    
}
