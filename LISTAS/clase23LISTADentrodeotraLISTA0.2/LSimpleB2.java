package MultiListas;

public class LSimpleB2 {
    private NodoB2 p;
    LSimpleB2(){
        p=null;
    }
    public NodoB2 getP() {
        return p;
    }
    public void setP(NodoB2 p) {
        this.p = p;
    }
    public void adicion(String a,String b,NodoP c){
        NodoB2 nue = new NodoB2();
        nue.setMarca(a);
        nue.setPlaca(b);
        nue.setA(c);
        if (getP()==null) {
            setP(nue);
        }else{
            NodoB2 r = getP();
            while(r.getSig() != null){
                r=r.getSig();
            }
            r.setSig(nue);
        }
    }
    public void mostrar(){
        NodoB2 w = getP();
        while (w!=null) {
            System.out.println("---------------------------------");
            System.out.print("- "+w.getPlaca()+" , "+w.getMarca()+" :");
            LSimpleP aux = new LSimpleP();
            aux.setP(w.getA());
            aux.mostrar();
            System.out.println("---------------------------------");
            w = w.getSig();
        }
    }
    public void mostrar2(){
        NodoB2 w = getP();
        while (w!=null) {
            System.out.println("---------------------------------");
            System.out.print("- "+w.getPlaca()+" , "+w.getMarca()+" :");
            NodoP r2 = w.getA();
            while (r2!=null) {
                System.out.println("\t"+r2.getNombre()+" "+r2.getEdad());
                r2=r2.getSig();
            }
            System.out.println("---------------------------------");
            w = w.getSig();
        }
    }
}
