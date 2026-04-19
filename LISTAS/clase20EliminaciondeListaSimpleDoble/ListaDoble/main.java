public class main {

    public static void main(String[] args){

        LSimpleP A = new LSimpleP();
        A.adicion(1, "Cuidemos el Agua");
        A.adicion(2, "Campos feriales");
        A.adicion(3, "Forestacion");
        A.adicion(4, "Las Mitocondrias");
        A.adicion(5, "Guerras en el mundo occidental");
        System.out.println("------------------------------");
        //A.mostrar();
        System.out.println("-----------------------------");
        
    LDobleA B = new LDobleA();

    Estudiante e1=new Estudiante(111, "Juan", "Quispe");
    Estudiante e2=new Estudiante(222, "Ana", "Tito");
    Estudiante e3=new Estudiante(333, "Maria", "Roca");
    Estudiante e4=new Estudiante(444, "Lucy", "Nina");
    Estudiante e5=new Estudiante(555, "Rocio", "Calle");
    Estudiante e6=new Estudiante(666, "Luis", "Rios");
    Estudiante e7=new Estudiante(777, "Bruno", "Mamani");
    Estudiante e8=new Estudiante(888, "Pedro", "Castillo");
    Estudiante e9=new Estudiante(999, "Sandra", "Tito");
    Estudiante e0=new Estudiante(000, "Norka", "Calle");


    Asignacion a1=new Asignacion(1, e1, e0);
    Asignacion a2=new Asignacion(2, e2, e9);
    Asignacion a3=new Asignacion(3, e3, e8);
    Asignacion a4=new Asignacion(4, e4, e7);
    Asignacion a5=new Asignacion(5, e5, e6);

    System.out.println(B.nroNodos());


    B.adicionarfinal(a1);
    B.adicionarfinal(a2);
    B.adicionarfinal(a3);
    B.adicionarfinal(a4);
    B.adicionarfinal(a5);
        System.out.println(B.nbrNod());
   // B.mostrar();
    

System.out.println("------------------------------");
    //conteo(A, B);
System.out.println("------------------------------");

    //mostra el titulo del proyecto donde participan estudiantes del apellido x
    
    } 
    
    public static void conteo(LSimpleP a, LDobleA b)
    {
        NodoP r1=a.getP();
        while(r1!=null){
            int c=0;
            NodoA r2=b.getP();
            while(r2!=null){
                if(r1.getNroproyecyo()==r2.getC().getNroproyecto())
                    c++;
                r2=r2.getSig();
            }
            System.out.println("Proyecto: "+r1.getTitulo()+" --> "+c);
            r1=r1.getSig();
        }
    }

    /*public static void veri(LSimpleP a, LDobleA b, String x)
    {
        NodoA r1=b.getP();
        while(r1!=null){
            
            NodoA r2=b.getP();
            while(r2!=null){
                if(r2.getC().getA().getPaterno().equals(x) ){
                    System.out.println("Proyecto>> "+r1.getC.getTitulo());}
                else{
                    if(r2.getC().getB().getPaterno().equals(x))
                    {
                        System.out.println("Proyecto >>"+r1.getTitulo());
                    }

                }    
            r2=r2.getSig();

            }
           
            r1=r1.getSig();
        }
    }*/
    
}
