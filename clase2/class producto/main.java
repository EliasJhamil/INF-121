import java.util.Vector;

public class main{
    public static void contar(Vector<Producto> A, String x){
        int c=0;
        for(int i=0; i<A.size();i++){
            if(A.elementAt(i).getTipo().equals(x)){
                c++;
            }
        }
        System.out.println("Cantidad: "+c);
    }
    public static boolean verifica(Vector<Producto> a,String x){
        for(int i=0;i<a.size();i++){
            if(a.get(i).getnombre().equals(x)){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args){
        Producto P1=new Producto();
        P1.print();
        Producto P2=new Producto("Papita ", "tuberculo ", "kilo ", 30);
        P2.print();

        Producto P3=new Producto("Chuño ", "Verdura ", "kilo ", 10);
        Producto P4=new Producto("Pollo ", "Carne ", "kilo ", 20);
        Producto P5=new Producto("Sandia ", "Fruta ", "Unidad ", 18);
        Producto P6=new Producto("Arroz ", "Cereal ", "Arroba ", 5);
      

        Vector<Producto> A=new Vector<Producto>();
        A.add(P1);
        A.add(P2);
        A.add(P3);
        A.add(P4);
        A.add(P5);
        A.add(P6);

        for(int i=0;i<=A.size()-1;i++){
            A.get(i).print();
        }
        contar(A,"Verdura ");
        System.out.println(verifica(A, "palta"));
    }
   
}





