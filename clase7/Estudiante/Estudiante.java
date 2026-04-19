public class Estudiante{
    private
    int ci;
    String nombre, materno , paterno;

    public
    Estudiante(int a, String b, String c, String d)
    {
        ci=a;
        nombre=b;
        paterno=c;
        materno=d;
        
    }

    public int getCi() {
        return ci;
    }

    public String getPaterno() {
        return paterno;
    }

    public String getMaterno() {
        return materno;
    }
    public String getNombre() {
        return nombre;
    }

    public void setCi(int ci) {
        this.ci = ci;
    }

    public void setMaterno(String materno) {
        this.materno = materno;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPaterno(String paterno) {
        this.paterno = paterno;
    }

    public void print()
    {
        System.out.println(" "+ci+" "+nombre+" "+paterno+" "+materno);
    }

   
}