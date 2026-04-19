public class LDCircularP {
    private
    NodoP p;
    public
    LDCircularP(){
        p = null;
    }

    public NodoP getP() {
        return p;
    }

    public void setP(NodoP p) {
        this.p = p;
    }
    public void addend(int a, int b, String c, int d){
        NodoP nue = new NodoP();
        nue.setDni1(a);
        nue.setDni2(b);
        nue.settitulo(c);
        nue.setpuntualcion(d);
        if(getP() == null){
            setP(nue);
            nue.setAnt(nue);
            nue.setSig(nue);
        }
        else{
            NodoP u = getP().getAnt();
            u.setSig(nue);
            nue.setAnt(u);
            nue.setSig(getP());
            getP().setAnt(nue);
        }
    }
    public void show(){
        if(getP() != null){
            NodoP r = getP();
            while(r.getSig() != getP()){
                System.out.println(r.getDni1()+" "+r.getDni2()+" "+r.gettitulo()+" "+r.getpuntualcion());
                r = r.getSig();
            }
            System.out.println(r.getDni1()+" "+r.getDni2()+" "+r.gettitulo()+" "+r.getpuntualcion());
        }
    }
}