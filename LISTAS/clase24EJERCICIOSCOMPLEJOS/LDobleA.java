public class LDobleA {
    private
    NodoA c;
    public
    LDobleA()
    {
        c=null;
    }
    public NodoA getC() {
        return c;
    }
    public void setC(NodoA c) {
        this.c = c;
    }
    public void mostrar()
    {  NodoA a=getC();
         while (a!=null)
          {
            a.mostrar();
            a=a.getSig();    
          }
    }

    public void adiprincipio(int a, String b, String c, String d, String e, String f, LSimpleI g)
     {  NodoA nue=new NodoA();
        nue.setIda(a);
        nue.setTipo(b);
        nue.setDescrip(c);
        nue.setFecha(d);
        nue.setHorario(e);
        nue.setLugar(f);
        nue.setA(g);
       if (getC()==null)
               setC(nue);
       else{
            nue.setSig(getC());
            getC().setAnt(nue);
            setC(nue);}
       
     }
    
}
