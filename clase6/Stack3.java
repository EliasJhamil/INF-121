import java.util.Stack;

public class Stack3 {
    public static void main(String[] args)
    {
        Stack<Libro> A=new Stack<Libro>();
        Libro L1=new Libro("posada", "Tu madre", 60);
        Libro L2=new Libro("posada", "Juan", 60);
        Libro L3=new Libro("posada", "Erika", 60);
        Libro L4=new Libro("posada", "Belinda", 60);
        Libro L5=new Libro("posada", "Erika", 60);

        A.push(L1);
        A.push(L2);
        A.push(L3);
        A.push(L4);
        A.push(L5);

        mostrar(A);
        //mostra los libros de x autor
        System.out.println("***************************"); 
        autorX(A,"Erika");
        // 3 mostrar los libros con mas de 100 paginas

        // 4 verificar si existe algun libro con el autor X
        // 5 Sean dos stacks intercambiar su primer elemento 
        Stack<Libro> B = new Stack<Libro>();
        Libro a1= new Libro("Odisea", "Alex", 120);
        Libro a2= new Libro("Lol", "Alex", 140);
        Libro a3= new Libro("Amar ayer", "Laura", 90);
        Libro a4= new Libro("Quinto Escalon", "Gustavo", 70);
        Libro a5= new Libro("Quimica pasada", "Leonardo", 203);

        B.push(a1);
        B.push(a2);
        B.push(a3);
        B.push(a4);
        B.push(a5);

        intercambiar(A,B);
        eje6(A, "Juan");
        autorX(A, "Pedro");
        verlibroconautor(A, "");

    }
    //3
    public static void verificar100pg(Stack<Libro> m, int z)
    {
        Stack<Libro> aux = new Stack<Libro>();
        while(!m.empty())
        {
            Libro px=m.pop();
            if(px.getnumpaginas()>=z)
            {
                px.mostrar();
            }
        }  
    }
    //4
    public static void verlibroconautor(Stack<Libro> a, String x)
    {
        boolean sw=false;
        Stack<Libro> p = new Stack<Libro>();
        while(!a.empty())
        {
            Libro ax=a.pop();
            if(ax.getautor().equals(x))
            {
                sw=true;
            }
            p.push(ax);
        } 
        if(sw){
            System.out.println("Existe");
        }
        else
        {
            System.out.println("No existe");
        }
        vaciar(a, p);
    }
    // 6
    public static void eje6(Stack<Libro> a, String x)
    {
        Stack<Libro> px = new Stack<Libro>();
        Stack<Libro> pz = new Stack<Libro>();
        while(!a.empty())
        {
            Libro ax=a.pop();
            if(ax.getautor().equals(x))
            {
                pz.push(ax);
            }
            else
            {
                px.push(ax);
            }
        }
        while(!px.empty())
        {
            pz.push(px.pop());
        }
        mostrar(pz);

        
    }
    //5
    public static void intercambiar(Stack<Libro> a, Stack<Libro> b)
    {
        Stack<Libro> aux1 = new Stack<Libro>();
        Stack<Libro> aux2 = new Stack<Libro>();
        vaciar(aux1, a);
        vaciar(aux2, b);
        a.push(aux2.pop());
        b.push(aux1.pop());
        vaciar(a, aux1);
        vaciar(b, aux2);
        mostrar(a);
        mostrar(b);
    }
    public static void autorX(Stack<Libro> w, String x)
    {
        Stack<Libro> q= new Stack<Libro>();
        while(!w.empty())
        {
            Libro ax=w.pop();
            if(ax.getautor().equals(x))
            {
                ax.mostrar();
            }
            q.push(ax);
        }
        vaciar(w,q);

    }
    public static void mostrar(Stack<Libro> a){
        Stack<Libro> aux=new Stack<Libro>();
        while(!a.empty()){
            Libro lx=a.pop();
            lx.mostrar();
            aux.push(lx);
        }
        vaciar(a,aux);
    }

    public static void vaciar(Stack<Libro> a, Stack<Libro> b)
    {
        while(!b.empty())
        {
            a.push(b.pop());
        }

    }
    
}
