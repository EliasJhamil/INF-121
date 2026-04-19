public class main {
    public static void main(String[] args)
    {
        PilaP p1=new PilaP();
        PilaP p2= new PilaP();
        PilaP p3= new PilaP();
        PilaP p4= new PilaP();
        

        Producto a1=new Producto("Papa", 50, 5);
        Producto a2=new Producto("Leche", 20, 7);
        Producto a3=new Producto("Lechuga", 28, 8);
        Producto a4=new Producto("Tomate", 31, 3);
        Producto a5=new Producto("Quinua", 25, 7);
        Producto a6=new Producto("Acelote", 36, 2);
        Producto a7=new Producto("Pepino", 21, 4);
        Producto a8=new Producto("Atun", 10, 2);
        Producto a9=new Producto("Carne", 15, 5);
        Producto a10=new Producto("Aceite", 16, 1);
       

        p1.adicionar(a1);
        p1.adicionar(a2);
        p1.adicionar(a3);
        p1.adicionar(a4);

        p2.adicionar(a5);
        p2.adicionar(a6);

        p3.adicionar(a7);
        p3.adicionar(a8);
        p3.adicionar(a9);

        p4.adicionar(a10);


        Carrito c1= new Carrito(1, p1);
        Carrito c2= new Carrito(2, p2);
        Carrito c3= new Carrito(3, p3);
        Carrito c4= new Carrito(4, p4);

        MultiColaC A=new MultiColaC();
        A.adicionar(1, c1);
        A.adicionar(2, c2);
        A.adicionar(2, c3);
        A.adicionar(3, c4);
 

        A.setNc(3);
        A.mostrar();
System.out.println("+++++++++++++++++++++++++++++++++++");
//ejer 2
        contar(A);

    //ejer 3 mostrarlos carritos con mas de 3 productos
        ejer3(A);

    // ejer 4 elimiar el primer elemento de cada carrito

        ejer4(A);

    }

    public static void contar(MultiColaC A)
    {

        for(int i=1; i<=A.getNc();i++)
        {
            int n=A.nroelem(i);
            for(int j=1; j<=n;j++)
            {
                Carrito cx = A.eliminar(i);
                System.out.println("Nro >>"+cx.getNroCarrito()+"------------>"+calcula(cx.getC()));
                A.adicionar(i, cx);
            }

        }
    }

    public static int calcula(PilaP a)
    {
        int s=0;
        PilaP aux = new PilaP();
        while (!a.esvacia()) {
            Producto px = a.eliminar();
            s=s+px.getPrecio()+px.getCantidad();
            aux.adicionar(px);
        }
        a.vaciar(aux);
        return s;
    }

    public static void ejer3(MultiColaC A)
    {
        for(int i=1; i<=A.getNc();i++)
        {
            int n=A.nroelem(i);
            for(int j=1; j<=n; j++)
            {
                Carrito cx=A.eliminar(i);
                if(ver(cx.getC())){
                    System.out.println("Nro carrito con mas de 3 productos> ----------->"+cx.getNroCarrito());
                    cx.mostrar();
                }
                A.adicionar(i, cx);
                
            }

        }
    }

    public static boolean ver(PilaP a)
    {
        PilaP aux = new PilaP();

        int c=0;
        boolean sw=false;
        while (!a.esvacia()) {
            Producto px = a.eliminar();
            c=c+1;
            if(c>=3){
                sw=true;
            }
            aux.adicionar(px);
        }
        a.vaciar(aux);
        return sw;
    }

    public static void ejer4(MultiColaC A)
    {
        for(int i=1; i<=A.getNc();i++)
        {
            int n=A.nroelem(i);
            for(int j=1; j<=n; j++)
            {
                PilaP aux = new PilaP();
                
                Carrito cx=A.eliminar(i);
                PilaP z=cx.getC();
                aux.vaciar(z);
                aux.eliminar(); 
                //z.vaciar(aux);
                z.vaciar(aux);
                

                A.adicionar(i, cx);
                
            }
        }
        A.mostrar();    
    }
    
    


    
}
