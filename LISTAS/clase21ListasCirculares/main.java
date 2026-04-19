

public class main{
    public static void main(String[] args) {
        LSCircularE A=new LSCircularE();
        Estudiante e1=new Estudiante(9870322, "Luis", "Huanca", "Nina");
        Estudiante e2=new Estudiante(747648368, "Ana", "Mamani", "Roca");
        Estudiante e3=new Estudiante(2358655, "Balbio", "Quispe", "Mamani");
        Estudiante e4=new Estudiante(1039285, "Roxxane", "Tapia", "Quispe");
        Estudiante e5=new Estudiante(458735, "Alex", "Rios", "Smith");
        Estudiante e6=new Estudiante(458735, "Dilan", "Ferreira", "Mamani");
     
       A.adifinal(e1);
       A.adifinal(e2);
       A.adifinal(e3);
       A.adifinal(e4);
       A.adifinal(e5);
       A.adifinal(e6);
       //A.mostar();

        //sea una lista doble circular de proyectos (ci1,ci2,tema,puntuacion)

        LDCircularP B=new LDCircularP();
        B.addend(11, 66, "Circuitos", 78);
        B.addend(22, 55, "Estructura", 90);
        B.addend(33, 88, "POO", 85);
        //B.show();   
        //solucion1(A, B);
        ejer3(A, B, "Circuitos");
        ejer5(B);
    }
    /*public static void solucion1(LSCircularE a, LDCircularP b)
    {
        
        System.out.println("SOLUCION 1");
        NodoP r1=b.getP();
        while (r1.getSig()!=b.getP()) {
            System.out.println(buscar(a, r1.getDni1()));
            System.out.println(buscar(a, r1.getDni2()));

        }
    }*/

  
    /*public static String buscar(LSCircularE a,int x)
    {

        NodoE r=a.getP();
        while (r.getSig()!=a.getP()) 
        {
            if (r.getE().getCi()==x) {
                return r.getE().getNom()+" "+r.getE().getPat()+" "+r.getE().getMat();
            r=r.getSig();
            }
        (r.getE().getCi()==x){
            return r.getE().getNom()+" "+r.getE().getPat()+" "+r.getE().getMat();}
        else{
        return "****";}   
    }
}*/

    public static void ejer3(LSCircularE a, LDCircularP b, String x)
    {
        System.out.println("EJERCICIO 3");
        NodoP r=b.getP();
        NodoE e=a.getP();
        if(r.gettitulo().equals(x)){
        
            
            
                System.out.println(e.getE().getNom());
                e=e.getSig();
                System.out.println(e.getE().getNom());

        } 
        else{
            r=r.getSig();
            for(int i=1; i==2;i++){
            e=e.getSig();
            e=e.getSig();}
        }

    }

    public static void ejer4(LSCircularE a, LDCircularP  b, String x)
    {
        NodoE r2=a.getP();
        while (r2.getSig()!=a.getP()) {
            if(r2.getE().getNom().equals(x))
            {
                System.out.println("busca");
            }
        }
        

    }

    public static void ejer5(LDCircularP a)
    {
        System.out.println("EJERCICIO 5");
        String nombre="";
        int max=0;
        NodoP p=a.getP();
        while(p.getSig()!=a.getP())
        {
            if(p.getpuntualcion()>max){
            max=p.getpuntualcion();
            nombre=p.gettitulo();
            
            p=p.getSig();

        }
        else
        {
            p=p.getSig();
        }
        }
        p=p.getSig();
        System.out.println("El proyecto con mas nota EL PROYECTO>> "+ nombre);

    }
}