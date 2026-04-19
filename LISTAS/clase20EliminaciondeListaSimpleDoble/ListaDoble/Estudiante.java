

public class Estudiante {
    private
    int ci;
    String nombre,paterno;

    public
    Estudiante(int a, String b, String c)
    {
        ci=a;
        nombre=b;
        paterno=c;
    }

    public int getCi() {
        return ci;
    }
    public String getNombre() {
        return nombre;
    }
    public String getPaterno() {
        return paterno;
    }
    public void setCi(int ci) {
        this.ci = ci;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPaterno(String paterno) {
        this.paterno = paterno;
    }

    public void mostrar()
    {
        System.out.println("\t"+">>"+nombre+" "+paterno+" "+ci);
    }
    
}
