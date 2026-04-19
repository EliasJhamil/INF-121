public class LDobleD {
    private 
    NodoD p;

    LDobleD()
    {
        p=null;
    }

    public NodoD getP() {
        return p;
    }
    public void setP(NodoD p) {
        this.p = p;
    }



    public void mostrar()
     {  NodoD w=getP();
         while (w!=null)
          {
               w.getD().mostrar();
               w=w.getSig();
          }
     }

     
    public void adifinal( Dueno x)
     {  NodoD nue=new NodoD();
        nue.setD(x); 
        if (getP()==null)
               setP(nue);
       else{
         NodoD w=getP();
         while (w.getSig()!=null)
               w=w.getSig();
         w.setSig(nue);
         nue.setAnt(w);
}
    
}

public int nroNodos()
{   int c=0;
     NodoD w=getP();
     while(w!=null)
     {    c=c+1;
           w=w.getSig();
     }
   return c;
}
}
