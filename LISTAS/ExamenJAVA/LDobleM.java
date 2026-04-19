public class LDobleM {
    private
    NodoM p;

    public
    LDobleM()
    {
        p=null;
    }

    public NodoM getP() {
        return p;
    }
    public void setP(NodoM p) {
        this.p = p;
    }



    public void mostrar()
    {  NodoM a=getP();
         while (a!=null)
          {
            a.mostrar();
            a=a.getSig();    
          }
    }

    public void adiprincipio(String a, String b, LDobleT d)
     {  NodoM nue=new NodoM();
        nue.setNombre(a);
        nue.setProfesor(b);
        nue.setR(d);
       if (getP()==null)
               setP(nue);
       else{
            nue.setSig(getP());
            getP().setAnt(nue);
            setP(nue);}
       
     }
    
}
