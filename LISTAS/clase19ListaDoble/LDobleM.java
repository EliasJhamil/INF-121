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


    public int nroNodos()
      {   int c=0;
           NodoM w=getP();
           while(w!=null)
           {    c=c+1;
                 w=w.getSig();
           }
         return c;
      }
    public void mostrar()
    {  NodoM a=getP();
         while (a!=null)
          {
            System.out.println(a.getNombre()+" "+a.getTipo()+" "+a.getEdad());
            a=a.getSig();    
          }
    }

    public void adiprincipio(String a,String b, int c)
     {  NodoM nue=new NodoM();
        nue.setNombre(a);
        nue.setTipo(b);
        nue.setEdad(c);
       if (getP()==null)
               setP(nue);
       else{
            nue.setSig(getP());
            getP().setAnt(nue);
            setP(nue);}
       
     }
    
    
}