public class main {
    public static void main(String[] args) {
        ListaDM  A = new ListaDM();

        A.adicionar(11,"Pepe", "Pen", "Perro", 2);
        A.adicionar(11,"Luis", "Mimi", "Gato", 2);
        A.adicionar(11,"Ariana", "Loki", "Perro", 2);
        A.adicionar(11,"Stefani", "Cangrejo", "Dodo", 200);
        A.adicionar(11,"Afton", "Freddy", "Oso", 2);
        A.mostrar();
        
        System.out.println("+++++++++++++++EJERCICIO 1++++++++++++++");
        nombreX(A, "Luis");
        System.out.println("+++++++++++++EJERCICIO 2++++++++++++++");
        ejer2(A, "Perro");
    }

    public static void nombreX(ListaDM a, String x)
    {
        NodoD r=a.getP();
        while(r!=null){
            if(r.getNombre().equals(x))
                System.out.println("\tMASCOTA: "+r.getEnl().getNombre()+" "+r.getEnl().getTipo()+" "+r.getEnl().getEdad());
            r=r.getSig();
        }
    }
    public static void ejer2(ListaDM a, String x)
    {
        int c=0;
        NodoD r=a.getP();
        while (r!=null) {
            if(r.getEnl().getTipo().equals(x))
            {
                c++;
                r=r.getSig();
            }
            else
            {
                r=r.getSig();
            }
        }
        System.out.println("La cantidad de mascotas de tipo "+x+" es de>>"+c);
    }
    
}
