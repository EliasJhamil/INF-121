public class Dueno {
    private
    int ci;
    String nombre;

    Dueno(String a, int b)
    {
        ci=b;
        nombre=a;
    }
    public void setCi(int ci) {
        this.ci = ci;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getCi() {
        return ci;
    }
    public String getNombre() {
        return nombre;
    }

    void mostrar()
    {
        System.out.println(" "+nombre+" "+ ci);
    }
}
