public class Museo {
    private
    String nombre, zona, direccion;
    int idmuseo;

    public

    Museo(String a, String b , String c, int d)
    {
        nombre=a;
        zona=b;
        direccion=c;
        idmuseo=d;
    }

    public String getDireccion() {
        return direccion;
    }
    public int getIdmuseo() {
        return idmuseo;
    }
    public String getNombre() {
        return nombre;
    }
    public String getZona() {
        return zona;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public void setIdmuseo(int idmuseo) {
        this.idmuseo = idmuseo;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    void mostrar()
    {
        System.out.println(nombre+" "+zona+" "+direccion+" "+idmuseo);
    }
    
}
