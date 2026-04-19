public class main {
    public static void main(String[] args)
    {
        CCircularL A= new CCircularL();
        A.adicionar('J');
        A.adicionar('H');
        A.adicionar('I');
        A.adicionar('M');
        A.adicionar('I');
        A.adicionar('L');
        A.mostrar();
        
        CCircularN B = new CCircularN();
        B.adicionar("Jhamil Mamani");
        B.adicionar("Akemy Rebeca");
        B.adicionar("Betty Magne");
        B.adicionar("Percy Mamani");
        System.out.println("ejer 2 +++++++++++++++++++++++++++++++++");
        B.mostrar();

        System.out.println("ejer 3+++++++++++++++++++++++++++++");


        CCircularP C= new CCircularP();
        Producto p1 = new Producto("Papa","Kilo", 50, 50);
        Producto p2 = new Producto("Sandia","Unidad", 25, 10);
        Producto p3 = new Producto("Lechuga","Arroba", 2, 200);

        C.adicionar(p1);
        C.adicionar(p2);
        C.adicionar(p3);

        C.mostrar();

        System.out.println("ejer 4");

        CCircularM D= new CCircularM();
        Mascota m1= new Mascota("Luli", "Perro", 12);
        Mascota m2= new Mascota("Bodoque", "Gato", 1);
        Mascota m3= new Mascota("Eutanacio", "Pez", 3);
        Mascota m4= new Mascota("Mbappe", "Tortuga", 12);
        D.adicionar(m1);
        D.adicionar(m2);
        D.adicionar(m3);
        D.adicionar(m4);
        D.mostrar();
        System.out.println("ejer 5");
// llavar el i-esimo producto al final
        llevar(C,3);

        System.out.println("ejer 6");
        llevar2(D, 1);

    }
    public static void llevar(CCircularP a, int i){
        CCircularP aux =new CCircularP();
        Producto ww= new Producto(null, null, i, i);
        int n=a.nroelem();
        for(int k=1; k<=n;k++)
        {
            Producto px=a.eliminar();
            if(k==1)
                ww=px; //la variable ya fue declarada arriba
            else
                aux.adicionar(px);  
        }
        a.vaciar(aux);
        a.adicionar(ww);
        a.mostrar();
    }
    public static void llevar2(CCircularM a , int i)
    {
        CCircularM aux = new CCircularM();
        int n=a.nroelem();
        Mascota ww= new Mascota(null, null, i);
        for(int k=1; k<=n;k++)
        {
            Mascota px=a.eliminar();
            if(k==1)
                ww=px;
            else
                aux.adicionar(px);
        }
        a.vaciar(aux);
        a.adicionar(ww);
        a.mostrar();
    }
    
}
