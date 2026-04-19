public class D_M {
    private
    Dueno d;
    Mascota m;

    D_M()
    {
        
    }
    D_M(Dueno a, Mascota b)
    {
        d=a;
        m=b;
    }
    public Dueno getD() {
        return d;
    }
    public Mascota getM() {
        return m;
    }
    public void setD(Dueno d) {
        this.d = d;
    }
    public void setM(Mascota m) {
        this.m = m;
    }

    void mostrar()
    {
        d.mostrar();
        m.print();
    }

    void print()
    {
        System.out.println("Imprime D-M pndj");
    }
    
}
