public class Proyecto {
    private
    String titulo,materia;
    Estudiante e;          //va a tener un objeto de tipo estudiante 
    public
    Proyecto(String a, String b, int ca, String da, String ea, String fa, int ga, int ha)
    {
        titulo=a;
        materia=b;
        e=new Estudiante(ca, da, ea, fa, ga, ha);
    }
    Proyecto(String b, int ca, String da, String ea, String fa, int ga, int ha)
    {
        titulo="Busqueda Infinita ";
        materia=b;
        e=new Estudiante(ca, da, ea, fa, ga, ha);
    }
    String gettitulo()
    {
        return titulo;
    }
    String getmateria()
    {
        return materia;
    }
    void settitulo(String a)
    {
        titulo=a;
    }
    void setmateria(String b)
    {
        materia=b;
    }
    void print()
    {
        System.out.println("EL proyecto es >>"+titulo+materia);
        e.print();
    }
}
