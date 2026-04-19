public class LSimpleMu {

    private
    NodoMu p;



    public
    LSimpleMu()
    {
        p=null;

    }

    public NodoMu getP() {
        return p;
    }

    public void setP(NodoMu p) {
        this.p = p;
    }

    public void adifinal(Museo x)
    {  
      NodoMu nue=new NodoMu();
      nue.setMu(x);
      
      if (getP()==null)
            setP(nue);
      else{
             NodoMu w=getP();
             while (w.getSig()!=null)
                      w=w.getSig();
             w.setSig(nue);
      }
   }
public void  mostrar()
   {  NodoMu g=getP();
        while (g!=null)
        {
            g.getMu().mostrar();
            g=g.getSig();
        }
    }

    
}

    

