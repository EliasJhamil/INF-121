import java.util.Stack;

public class mainPila {
    public static void main(String[] args) {
        PilaE A = new PilaE();
        Estudiante e1 = new Estudiante(9870322, "Carlos", "Juancarlos", "Bodoque");
        Estudiante e2 = new Estudiante(9870322, "Carlos", "Castillo", "Mamani");
        Estudiante e3 = new Estudiante(9870322, "Carlos", "Mamani", "Gusmaz");
        Estudiante e4 = new Estudiante(9870322, "Carlos", "Quispe", "Mamani");
        Estudiante e5 = new Estudiante(9870322, "Carlos", "Araquipa", "Quispe");

        A.adicionar(e1);
        A.adicionar(e2);
        A.adicionar(e3);
        A.adicionar(e4);
        A.adicionar(e5);
        A.mostrar();

        contar(A, "Mamani");

        PilaP P= new PilaP();
        Proyectos py1 = new Proyectos("Vias tren", 111, 444, 70);
         Proyectos py2 = new Proyectos("Historia detren", 333, 555, 54);
         Proyectos py3 = new Proyectos("PC desktop", 222, 666, 10);

        P.adicionar(py1);
        P.adicionar(py2);
        P.adicionar(py3);
        P.mostrar();
        proyectos(A, P);
    }

    public static void contar(PilaE a, String x) {
        int c = 0;

        PilaE aa = new PilaE();
        while (!a.esvacia())
            
        {
            Estudiante ax = a.eliminar();
            if (ax.getPaterno().equals(x) || ax.getMaterno().equals(x)) // || significa or
                c++;
            aa.adicionar(ax);

        }
        System.out.println("Cnatidad>> " + c);
        a.vaciar(aa); // se vacia para no perder los datos

    }
    public static String busca(PilaE a, int cx)
    {
        String nx="";
        PilaE aa = new PilaE();
        while(!a.esvacia());
        {
            Estudiante ax=a.eliminar();
            if(ax.getCi()==cx)
                nx=ax.getNombre();
            aa.adicionar(ax);
        }
        a.vaciar(aa);
        return nx;
    }

    public static void proyectos(PilaE A, PilaP B )
    {
        PilaP BB=new PilaP();
        while(!B.esvacia());
        {
            Proyectos px=B.eliminar();
            System.out.println(px.getTitulo()+" "+busca(A,px.getC1())+" "+busca(A,px.getC2())+" "+px.getNota());
            BB.adicionar(px);
            
        }
        B.vaciar(BB);
    }



}
