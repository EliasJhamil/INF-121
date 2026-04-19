public class Partido {
    private
    String fecha, hora;
    int nroGE1,nroGE2;

    public

    Partido(String a, String b, int c, int d)
    {
        fecha=a;
        hora=b;
        nroGE1=c;
        nroGE2=d;
    }

    public String getFecha() {
        return fecha;
    }
    public String getHora() {
        return hora;
    }
    public int getNroGE1() {
        return nroGE1;
    }
    public int getNroGE2() {
        return nroGE2;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    public void setHora(String hora) {
        this.hora = hora;
    }
    public void setNroGE1(int nroGE1) {
        this.nroGE1 = nroGE1;
    }
    public void setNroGE2(int nroGE2) {
        this.nroGE2 = nroGE2;
    }

    void mostrar()
    {
        System.out.println(fecha+" "+ hora + " "+ nroGE1+" "+nroGE2);
    }
}
