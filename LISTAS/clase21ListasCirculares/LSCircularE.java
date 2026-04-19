//nue.setsig(getP) esto es lo que hace que sea circular en la lista simple

public class LSCircularE {
    private
    NodoE p;
    LSCircularE(){
       p=null;
    }

    public NodoE getP() {
        return p;
    }

    public void setP(NodoE p) {
        this.p = p;
    }
    public void adifinal(Estudiante a){
        NodoE nue=new NodoE();
        nue.setE(a);
        if (getP()==null){
            setP(nue);
            nue.setSig(nue);
        }
        else {
            NodoE r=getP();
            while (r.getSig()!=getP()){
                r=r.getSig();
            }
            r.setSig(nue);
            nue.setSig(getP());
        }

    }
    public void mostar(){
        if (getP()!=null){
            NodoE r=getP();
            while (r.getSig()!=getP()){
                r.getE().mostrar();
                r=r.getSig();
            }
            r.getE().mostrar();
            System.out.println("\t");
        }

    }
}