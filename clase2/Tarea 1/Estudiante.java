public class Estudiante{
    private
    String nombre,apellido,proyecto;
    public
    Estudiante()
    {
        nombre="Jhamil";
        apellido="Colque";
        proyecto="P1";
    }
    Estudiante(String a,String b,String c)
    {
        nombre=a;
        apellido=b;
        proyecto=c;
    }
    

    void print()
    {
        System.out.println("Nombre del Estudiante>> "+nombre+" Apellido>> "+apellido+" Proyecto>> "+proyecto);
    }
    String getnom()
    {
        return nombre;
    }
    String getapell()
    {
        return apellido;
    }
    String getpro()
    {
        return proyecto;
    }

}