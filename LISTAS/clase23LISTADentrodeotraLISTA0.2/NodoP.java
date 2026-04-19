package MultiListas;

public class NodoP {
    private String nombre;
    private int edad;
    private NodoP sig;
    NodoP(){
        sig=null;
    }
    public int getEdad() {
        return edad;
    }
    public String getNombre() {
        return nombre;
    }
    public NodoP getSig() {
        return sig;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setSig(NodoP sig) {
        this.sig = sig;
    }
    
}
