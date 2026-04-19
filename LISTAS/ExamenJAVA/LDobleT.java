public class LDobleT {
    private
    NodoT p;

    public
    LDobleT()
    {
        p=null;
    }

    public NodoT getP() {
        return p;
    }
    public void setP(NodoT p) {
        this.p = p;
    }



    public void mostrar()
    {  NodoT a=getP();
         while (a!=null)
          {
            a.mostrar();
            a=a.getSig();    
          }
    }

    public void adiprincipio(String a, String b, int c)
     {  NodoT nue=new NodoT();
        nue.setTitulo(a);
        nue.setTipo(b);
        nue.setCiEst(c);
       if (getP()==null)
               setP(nue);
       else{
            nue.setSig(getP());
            getP().setAnt(nue);
            setP(nue);}
       
     }
    
}
