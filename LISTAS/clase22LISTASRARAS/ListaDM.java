public class ListaDM {
    private 
    NodoD p;

    public
    ListaDM()
    {
        p=null;
    }

    public NodoD getP() {
        return p;
    }
    public void setP(NodoD p) {
        this.p = p;
    }
    public void adicionar(int a, String b, String c, String d, int e)
    {  
        NodoD nueD=new NodoD();
        nueD.setCi(a);
        nueD.setNombre(b);
        
        NodoM nueM=new NodoM();
        nueM.setNombre(c);
        nueM.setTipo(d);
        nueM.setEdad(e);
        
        nueD.setEnl(nueM);
        
        if(getP()==null)
            setP(nueD);
        else{
            NodoD r=getP();
            while(r.getSig()!=null)
                r=r.getSig();
            r.setSig(nueD);
        }
    }
    public void mostrar()
    {
        NodoD r=getP();
        while(r!=null)
        {
            System.out.println("DUENO: "+r.getCi()+" "+r.getNombre());
            System.out.println("\tMASCOTA: "+r.getEnl().getNombre()+" "+r.getEnl().getTipo()+" "+r.getEnl().getEdad());
            r=r.getSig();
        }
    }
    
}
