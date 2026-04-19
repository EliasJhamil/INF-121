import java.util.Vector;
public class main {
public static boolean verifica(Vector<Vendedor> a,String x){
    for(int i=0;i<a.size();i++){
        if(a.get(i).getNombre().equals(x)){
            return true;
        }
    }
    return false;
}


    
    public static void main(String[] args){
        Vendedor V1= new Vendedor();
        Vendedor V2= new Vendedor("Alex ", "Dacosta Colque");
        Vendedor V3= new Vendedor("Juan " ,"Quispe Lopez" );
        Vendedor V4= new Vendedor("Enrique " ,"Catolica Mamani" );
        Vendedor V5= new Vendedor("Israel " ,"Maluma Quispe" );

        Vector<Vendedor> A=new Vector<Vendedor>();
        A.add(V1);
        A.add(V2);
        A.add(V3);
        A.add(V4);
        A.add(V5);
        
        for(int i = 0; i<=A.size()-1;i++){
            A.get(i).print();
        }
        System.out.println(verifica(A, "Alex "));


    }
}
