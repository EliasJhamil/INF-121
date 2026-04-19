public class LSimpleB2 {

    private NodoB2 p;

    public LSimpleB2() {
        p = null;
    }

    public void adiFinal(int a, String b, NodoP c) {
        NodoB2 nue = new NodoB2();
        nue.setPlaca(a);
        nue.setMarca(b);
        nue.setDp(c);
        if (getP() == null) {
            setP(nue);
        } else {
            NodoB2 z = getP();
            while (z.getSig() != null) {
                z = z.getSig();
            }
            z.setSig(nue);
        }
    }

    public void mostrar() {
        NodoB2 z = getP();
        while (z != null) {
            System.out.println("Bus(" + z.getPlaca() + " / " + z.getMarca() + ")");
            LSimpleP aux = new LSimpleP();
            aux.setP(z.getDp());
            aux.mostrar();
            z = z.getSig();
        }
    }

    public void mostrar2() {
        NodoB2 z = getP();
        while (z != null) {
            System.out.println("Bus(" + z.getPlaca() + " / " + z.getMarca() + ")");
            NodoP r = z.getDp();
            while (r != null) {
                System.out.println("\tPasajero(" + r.getNombre() + "/" + r.getEdad() + ")");
                r = r.getSig();
            }
            z = z.getSig();
        }
    }

    public NodoB2 getP() {
        return p;
    }

    public void setP(NodoB2 p) {
        this.p = p;
    }
}