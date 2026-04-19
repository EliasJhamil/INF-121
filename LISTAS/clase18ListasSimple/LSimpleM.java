public class LSimpleM {
    private
    NodoM p;



    public
    LSimpleM()
    {
        p=null;

    }

    public NodoM getP() {
        return p;
    }

    public void setP(NodoM p) {
        this.p = p;
    }

    public void adifinal(Mascota x)
    {  
      NodoM nue=new NodoM();
      nue.setMascota(x);
      
      if (getP()==null)
            setP(nue);
      else{
             NodoM w=getP();
             while (w.getSig()!=null)
                      w=w.getSig();
             w.setSig(nue);
      }
   }
public void  mostrar()
   {  NodoM g=getP();
        while (g!=null)
        {
            g.getMascota().mostrar();
            g=g.getSig();
        }
    }

    
}
