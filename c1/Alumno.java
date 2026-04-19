public class Alumno{
    private
    String nombre, apellido;
    int edad;
    public 
    Alumno(String a, String b, int c)
    {
        nombre=a;
        apellido=b;
        edad=c;
    }

    public String getApellido() {
        return apellido;
    }
    public int getEdad() {
        return edad;
    }
    public String getNombre() {
        return nombre;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    void print()
    {
        System.out.println(nombre+" "+apellido+" "+edad);
    }
}