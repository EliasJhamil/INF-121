public class Equipo{
    private
    String nombre;
    int nroJ, nroJS;
    public
    Equipo(String a, int b, int c)
    {
        nombre=a;
        nroJ=b;
        nroJS=c;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNroJ() {
        return nroJ;
    }

    public int getNroJS() {
        return nroJS;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setNroJ(int nroJ) {
        this.nroJ = nroJ;
    }

    public void setNroJS(int nroJS) {
        this.nroJS = nroJS;
    }
    void mostrar()
    {
        System.out.println(nombre+" "+ nroJS +" "+nroJS);
    }
}