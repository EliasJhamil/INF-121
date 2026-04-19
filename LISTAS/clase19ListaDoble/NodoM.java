public class NodoM{
    private
    String nombre, tipo;
    int edad;
    NodoM ant, sig;

    public

    NodoM(){
        ant=sig=null;
    }

    public NodoM getAnt() {
        return ant;
    }
    public int getEdad() {
        return edad;
    }
    public String getNombre() {
        return nombre;
    }
    public NodoM getSig() {
        return sig;
    }
    public String getTipo() {
        return tipo;
    }
    public void setAnt(NodoM ant) {
        this.ant = ant;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setSig(NodoM sig) {
        this.sig = sig;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }


    void mostrar()
    {
        System.out.println(nombre+" "+tipo+" "+edad);
    }

    
}