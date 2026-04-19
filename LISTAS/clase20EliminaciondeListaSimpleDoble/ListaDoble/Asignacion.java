

public class Asignacion {
    private
    int nroproyecto;
    Estudiante a,b;

    public

    Asignacion(int c, Estudiante x, Estudiante y)
    {
        nroproyecto=c;
        a=x;
        b=y;
    }


    public Estudiante getA() {
        return a;
    }
    public Estudiante getB() {
        return b;
    }
    public int getNroproyecto() {
        return nroproyecto;
    }

    public void setA(Estudiante a) {
        this.a = a;
    }
    

    public void setB(Estudiante b) {
        this.b = b;
    }

    public void setNroproyecto(int nroproyecto) {
        this.nroproyecto = nroproyecto;
    }

    public void mostrar()
    {
        System.out.println("#"+nroproyecto);
        a.mostrar();
        b.mostrar();
    }
    
}
