



public class LDobleA {
    private
    NodoA p;
    public
    LDobleA(){
        p = null;
    }

    public NodoA getP() {
        return p;
    }

    public void setP(NodoA p) {
        this.p = p;
    }
    public int nbrNod(){
        int c = 0;
        NodoA w = getP();
        while(w!=null){
            c = c + 1;
            w = w.getSig();
        }
        return c;
    }
    public void mostrar(){
        NodoA a = getP();
        while(a!=null){
            a.getC().mostrar();
            a = a.getSig();
        }
    }
    public void adicionarfinal(Asignacion x){
        NodoA nue = new NodoA();
        nue.setC(x);
        if(getP()==null){
            setP(nue);
        }
        else{
            NodoA w = getP();
            while(w.getSig()!=null){
                w = w.getSig();
            }
            w.setSig(nue);
            w.setAnt(w);
        }
    }

    

    public int nroNodos()
        {   int c=0;
        NodoA w=getP();
        while(w!=null)
        {    c=c+1;
           w=w.getSig();
        }
    return c;
    }
    
}
