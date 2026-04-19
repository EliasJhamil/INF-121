public class Propietario {

    private int ci;
    private String nombre, pat, mat, dir;
    private CCircularM m;

    public Propietario() {
    }

    public Propietario(int ci, String nombre, String pat, String mat, String dir, CCircularM m) {
        this.ci = ci;
        this.nombre = nombre;
        this.pat = pat;
        this.mat = mat;
        this.dir = dir;
        this.m = m;
    }

    public void mostrar() {
        System.out.println("Propietario [" + ci + " " + nombre + " " + pat + " " + mat + " " + ci + "]");
        m.mostrar();
    }

    public int getCi() {
        return ci;
    }

    public void setCi(int ci) {
        this.ci = ci;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getPat() {
        return pat;
    }

    public void setPat(String pat) {
        this.pat = pat;
    }

    public String getMat() {
        return mat;
    }

    public void setMat(String mat) {
        this.mat = mat;
    }

    public String getDir() {
        return dir;
    }

    public void setDir(String dir) {
        this.dir = dir;
    }

    public CCircularM getM() {
        return m;
    }

    public void setM(CCircularM m) {
        this.m = m;
    }

}