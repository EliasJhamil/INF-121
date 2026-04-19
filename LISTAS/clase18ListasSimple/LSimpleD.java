public class LSimpleD {
    private
    NodoD p;

    public
    LSimpleD()
    {
        p=null;

    }

    public NodoD getP() {
        return p;
    }

    public void setP(NodoD p) {
        this.p = p;
    }

    public void adifinal(String n, int nro)
    {  
      NodoD nue=new NodoD();
      nue.setNombre(n);
      nue.setNromascotas(nro);
      if (getP()==null)
            setP(nue);
      else{
             NodoD w=getP();
             while (w.getSig()!=null)
                      w=w.getSig();
             w.setSig(nue);
      }
   }
public void  mostrar()
   {  NodoD g=getP();
        while (g!=null)
        {
            System.out.println(g.getNombre()+" "+g.getNromascotas());
            g=g.getSig();
        }
    }
    
}
