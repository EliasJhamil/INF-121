

public class main{
    public static void main(String[] args) {
        //lista dfe estudiantes ci nom patern mat nota
        //un metodo  funcion de los objetos definidos dentro de una clase
        LSimpleE E1 = new LSimpleE();

        E1.add("Melissa", "Candela", "Canales",18);
        E1.add("Daniel", "Collado", "Quispe",45);
        E1.add("Daniela", "Batista", "Espejo",98);
        E1.add("Edson", "Taruel", "Mamani",52);
        E1.add("Laura", "Canales", "Macia", 76);
        E1.add("Dennise", "Campos", "Batista", 87);
        E1.add("Adriana", "Mamani", "Espejo", 41);
        E1.add("Ramiro", "Mariscal", "Candela", 91);
        E1.add("Sergio", "Macia", "Real", 12);
        E1.add("Danner", "Mamani", "Torrejon",98);

        mostrar(E1.getP());  //se lo invoca  de manera directa 
        //E1.mostrar2(E1.getP());  // necesita del objeto
        //ejer2(E1.getP());
        System.out.println("CONTAR APROVADOS");
        System.out.println(contar(E1.getP()));
        System.out.println("CONTAR");
        System.out.println(contar1(E1.getP()));
        System.out.println("SUMA");
        System.out.println(suma(E1.getP()));
        System.out.println("VERIFICA");
        System.out.println(verifica(E1.getP(), "Melissa"));
        // cuantos estudiantes tienen el apellido x
        System.out.println("EJERCICIO 6");
        System.out.println(ejer6(E1.getP(), "Mamani"));
        // cuantos estudiantes tienen la nota x
        System.out.println("EJERCICIO 7");
        System.out.println(ejer7(E1.getP(), 52));
        //determinar la mayor nota
        System.out.println("EJERCICIO 8");
        System.out.println(ejer8(E1.getP()));
        
    }
    public static void mostrar(NodoE r)
    {
        if (r!=null) {
            System.out.println(r.getNom());
            mostrar(r.getSig());
        }
        else
        System.out.println("FIN  DE LA LISTA");
    }

    public static void ejer2(NodoE r)
    {
        if (r!=null) {
            if (r.getNota()>=51)
                System.out.println(r.getNom()); 
            ejer2(r.getSig());     
        }
        else
        System.out.println("FIN  DE LA LISTA");
    }

    

    public static int contar(NodoE r)
    {   
        int c=0;
        if(r!=null)
        {
            if (r.getNota()>=51) 
                return contar(r.getSig())+1;
            return contar(r.getSig());    
        }
        else{
            return 0;
        }
        
    }

    public static int contar1(NodoE r){
        if (r!=null) {
            int c=contar1(r.getSig());
            if (r.getNota() >= 51) {
                c+=1;
            }
            return c;
        }else{
            return 0;
        }
    }

    public static boolean verifica(NodoE r, String x)
    {
        if (r!=null) {
            if (r.getNom().equals(x)) {  //si encontramos ya noo hay necesidad de seguir buscado asi que paramos
                return true;
            }
            return verifica(r.getSig(), x);
        }
        else
        {
            return false;  // si nunca llego a encontrar un nombre
        }
    }

    public static int ejer6(NodoE r, String x){
        if (r!=null) {
            int c=ejer6(r.getSig(), x);
            if (r.getPater().equals(x)) {
                c+=1;
            }
            return c;
        }else{
            return 0;
        }
    }
    public static int ejer7(NodoE r, int x){
        if (r!=null) {
            int c=ejer7(r.getSig(), x);
            if (r.getNota()==x) {
                c+=1;
            }
            return c;
        }else{
            return 0;
        }
    }
    /*public static int ejer8(NodoE r,int may){
        
        if (r!=null) {
            if (r.getNota()>=may) {
                may=r.getNota();
                ejer8(r.getSig(), may);
            }
            else{
                may=
                ejer8(r.getSig(),may);
            } 
        return may;
            
        }
        else{
            return 0;
        }
    }*/

    public static int ejer8(NodoE r){
        if (r!=null) {
            int m = ejer8(r.getSig());
            if (r.getNota()>m) {
                m=r.getNota();
            }
            return m;
        }else{
            return 0;
        }
    }
    public static int suma(NodoE r){
        if (r!=null) {
            if (r.getNota()>=51) 
                return suma(r.getSig())+r.getNota();
            return suma(r.getSig());
        }else{
            return 0;
        }
    }
}