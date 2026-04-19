import java.util.Vector;

public class main{

public static void verpro(Vector<Estudiante> A, String x)
    {
        for(int i=0;i<=A.size()-1;i++)
        {
            if(A.get(i).getpro().equals(x))
            {
                System.out.println("El estudiante con el proyecto>> "+A.get(i).getpro()+" es "+A.get(i).getnom());
            }
            /*else
            {
                System.out.println("El estudiante >> "+A.get(i).getnom()+" no tiene el proyecto>> "+A.get(i).getpro().equals(x));
            }*/
            else
            {
                System.out.println("El estudiante >> "+A.get(i).getnom()+" no tiene el proyecto>> "+x);
            }
        }
    }

    public static void vernom(Vector<Estudiante> A,String x)
    {
        int c = 0;
        for(int i=0; i<=A.size()-1;i++)
        {
            if(A.get(i).getnom().equals(x))
            {
                c=c+1;
            }
        }
        System.out.println("La cantidad de nombres es>> "+c);
    }


    public static void main(String[] args){
        Estudiante E1=new Estudiante("Alex", "Castillo", "P2");
        Estudiante E2=new Estudiante("Manuel", "Quispe", "P3");
        Estudiante E3=new Estudiante("Eliot", "Smith", "P2");
        Estudiante E4=new Estudiante();

        Vector<Estudiante> A=new Vector<Estudiante>();
        A.add(E1);
        A.add(E2);
        A.add(E3);
        A.add(E4);
        /*for(int i=0;i<=A.size();i++)
        {
            A.get(i).print();
        }*/
        verpro(A, "P2");
    }
    
    
}
