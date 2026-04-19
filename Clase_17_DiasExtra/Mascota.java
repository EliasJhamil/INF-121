public class Mascota{
    private
    String nombre, especie;
    int edad;
    public 
    Mascota(String a, String b , int c)
    {
            nombre=a;
            especie=b;
            edad=c;
    }
    public int getEdad() {
        return edad;
    }
    public String getEspecie() {
        return especie;
    }
    public String getNombre() {
        return nombre;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    void mostrar()
    {
        System.out.println(nombre+" "+edad+" "+especie);
    }
}