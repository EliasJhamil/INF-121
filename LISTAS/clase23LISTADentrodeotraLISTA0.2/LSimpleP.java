package MultiListas;

public class LSimpleP {
    private NodoP p;
    LSimpleP(){
        p=null;
    }
    public NodoP getP() {
        return p;
    }
    public void setP(NodoP p) {
        this.p = p;
    }
    public void adicion(String a,int b){
        NodoP nue = new NodoP();
        nue.setEdad(b);
        nue.setNombre(a);
        if (getP()==null) {
            setP(nue);
        }else{
            NodoP r = getP();
            while(r.getSig() != null){
                r=r.getSig();
            }
            r.setSig(nue);
        }
    }
    public void mostrar(){
        System.out.println();
        NodoP w = getP();
        while (w!=null) {
            System.out.println("< "+w.getNombre()+" "+w.getEdad()+" >");
            w = w.getSig();
        }
    }
}
