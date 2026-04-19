public class main {
    public static void main(String[] args) {
        NodoE nue=new NodoE();
        nue.setNombre("Jhamil");
        nue.setNota(55);
        ArbolBBE A=new ArbolBBE();
        A.setRaiz(nue);
        
        
        A.crear(6);
        System.out.println("----------------IMPRESION DEL METODO INORDER-----------------");
        A.inorder(nue);
        System.out.println("----------------MOSTRAR ESTUDIANTE DE LA NOTA X-----------------");
        System.out.println(buscar(A, 60));
        System.out.println("----------------MAYOR NOTA-----------------");
        System.out.println(mayor(A));
        System.out.println("----------------MENOR NOTA-----------------");
        System.out.println(menor(A));
        System.out.println("----------------MAYORES A X-----------------");
        mayoresax(A, 50);
    }
    //BUSCAR LA NOTA X Y MOSTRA EL NOMBRE
    public static String buscar(ArbolBBE a,int x) {
        NodoE r = a.getRaiz();
        while (r != null) {
            if (x > r.getNota()) {
                r = r.getDer();
            } else {
                if (x < r.getNota()) {
                    r = r.getIzq();
                } else {
                    return r.getNombre();
                }
            }
        }
        return "No existe estudiante con esa nota";
    }
    //MOSTRAR EL NOMBRE CON LA MAYOR NOTA
    public static int mayor(ArbolBBE a)
    {
        NodoE r=a.getRaiz();
        while (r.getDer()!=null) {
            r=r.getDer();
        }
        return r.getNota();  
    }
    //MOSTRAR EL NOMBRE CON LA MENOR NOTA
    public static int menor(ArbolBBE a)
    {
        NodoE r=a.getRaiz();
        while (r.getIzq()!=null) {
            r=r.getIzq();
        }
        return r.getNota();  
    }
    //MAYORES A X
    public static void mayoresax(ArbolBBE a,int x)
    {
        NodoE r=a.getRaiz();
        if(r.getNota()<x)
        {
            
            inorderde(r.getDer(), x);
        }
        else{
            if (r.getNota()>x) {
                inorderiz(a.getRaiz(),x);
            }
        }
    }
    public static void inorderiz(NodoE r,int x)
    {
        if(r!=null)
        {
            if (r.getNota()>x) {
                inorderiz(r.getIzq(),x);
                System.out.println(r.getNombre()+" "+r.getNota());
                inorderiz(r.getDer(),x);
            }
            else
            {
                inorderiz(r.getIzq(),x);
                
                inorderiz(r.getDer(),x);
            }
            
        }
    }

    public static void inorderde(NodoE r,int x)
    {
        if(r!=null)
        {
            if (r.getNota()<x) {
                r=r.getDer();
                inorderiz(r.getIzq(),x);
                System.out.println(r.getNombre()+" "+r.getNota());
                inorderiz(r.getDer(),x);
            }
            else
            {
                inorderiz(r.getIzq(),x);
                
                inorderiz(r.getDer(),x);
            }
            
        }
    }

   
}
