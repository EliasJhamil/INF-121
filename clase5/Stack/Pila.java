
import java.util.*;

public class Pila{
        
    public static void main(String[] args)
    {
        Stack A= new Stack<>();

        A.push("aa");
        A.push("bb");
        A.push("cc");
        A.push("dd");
        System.out.println("STACK : "+A);

      //El integer es para indicar que nuestro vector solo tendra numeros numeros
        
        Stack<Integer> B = new Stack<Integer>();
        System.out.println("Cuantos numeros quieres que tenga tu pila");
        llenar(Leer.datoInt(),B);
        
        System.out.println("STACK de numeros "+B);


        Stack<Integer> C = new Stack<Integer>();
        System.out.println("Cuantos numeros quieres que tenga tu pila");
        llenar(Leer.datoInt(), C);
        /*System.out.println("STACK de numeros "+C);
        System.out.println("Verificar");
        verificar(C, Leer.datoInt());
        System.out.println("Contar");
        contar(C, Leer.datoInt());
        System.out.println("Se repite");
        repite(C, Leer.datoInt());
        System.out.println("Verificar 2");*/
        verificarpilas(C,B.lastElement()); // usas el pop tambien B.pop()
        
        // el vaciado los llava a otra pila
        // el push apila y el pov desapila
        // el search busca
        // buscar metodos para usar en una pila 
    }
    public static void verificar(Stack<Integer> a,int x){
        Stack<Integer> aux=new Stack<>();
        boolean sw=false;
        while(!a.empty()){
            int elem=a.pop();
            if(elem==x){
                sw=true;
            }
            aux.push(elem);
        }
        while(!aux.empty()){
            a.push(aux.pop());
        }
        if(sw){
            System.out.println("existe");
        }
        else{
            System.out.println("no existe");
        }
    }
    public static void repite(Stack<Integer> a,int x){
        Stack<Integer> aux=new Stack<>();
        boolean sw=false;
        while(!a.empty()){
            int elem=a.pop();
            if(elem==x){
                sw=true;
            }
            aux.push(elem);
        }
        while(!aux.empty()){
            a.push(aux.pop());
        }
        if(sw){
            System.out.println("Se repite");
        }
        else{
            System.out.println("No se repite");
        }
    }
    public static void contar(Stack<Integer> a,int x){

        Stack<Integer> aux=new Stack<>();
        
        int c;
        c=0;
        
        while(!a.empty()){
            int elem=a.pop();
            if(elem==x){
            c++;   
            }
            aux.push(elem);
        }
        while(!aux.empty()){
            a.push(aux.pop());
        }
        if(c>0){
            System.out.println("existe>> "+c);
        }
    }
    public static void verificarpilas(Stack<Integer> a,int x){
        Stack<Integer> aux=new Stack<>();
        boolean sw=false;
        while(!a.empty()){
            int ult=a.pop();
            if(ult==x){
                sw=true;
            }
            aux.push(ult);
        }
        while(!aux.empty()){
            a.push(aux.pop());
        }
        if(sw){
            System.out.println("Se repite el primer el ultimo numero de la pila");
        }
        else{
            System.out.println("No se repite ");
        }
    }

   

    

    public static void llenar(int n ,Stack<Integer> a){
            for (int i = 0; i < n; i++) {
                a.push(Leer.datoInt());
            }
        }
    }



