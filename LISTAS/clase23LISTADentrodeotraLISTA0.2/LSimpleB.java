package MultiListas;

public class LSimpleB {
    private NodoB p;
    LSimpleB(){
        p=null;
    }
    public NodoB getP() {
        return p;
    }
    public void setP(NodoB p) {
        this.p = p;
    }
    public void adicion(String a,String b,LSimpleP c){
        NodoB nue = new NodoB();
        nue.setMarca(b);
        nue.setPlaca(a);
        nue.setA(c);
        if (getP()==null) {
            setP(nue);
        }else{
            NodoB r = getP();
            while(r.getSig() != null){
                r=r.getSig();
            }
            r.setSig(nue);
        }
    }
    public void mostrar(){
        NodoB w = getP();
        while (w!=null) {
            System.out.println("---------------------------------");
            System.out.print("- "+w.getPlaca()+" , "+w.getMarca()+" :");
            w.getA().mostrar();
            System.out.println("---------------------------------");
            w = w.getSig();
        }
    }
}
