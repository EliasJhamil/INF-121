public class main {
    public static void main(String[] args) {
        ArbolBP A=new ArbolBP();
        A.setRaiz(new NodoOP());
        A.crear(A.getRaiz());
        //System.out.println("RECORRIDO POSTORDEN");
        //A.postorden(A.getRaiz());  //metodo recursivo;
        //preorde
        //System.out.println("RECORRIDO PREORDEN");
        //A.preorden(A.getRaiz());
        //inorden
        //System.out.println("RECORRIDO INORDEN");
        A.inorden(A.getRaiz());
        //contarnodos
        //System.out.println(A.contarnodos(A.getRaiz()));
        System.out.println(verifica(A.getRaiz(), "jhamil"));
        System.out.println("CONTAR HOJAS");
        mostH(A.getRaiz());
        //mostrar

        //verificar si existe el nombre x
    }
    public static boolean verifica(NodoOP r, String x)
    {
        
        if (r!=null) {
            if (r.getA().getNom().equals(x)) {
                return true;
            }
            verifica(r.getIzq(), x);
            verifica(r.getDer(), x);
        }
        return false;
        
    }
    public static void mostH(NodoOP r){
        if(r!=null){
            mostH(r.getIzq());
            mostH(r.getDer());
            if(r.getIzq()==null || r.getDer()==null){
                r.getA().mostra();
            }
        }
    }
        //verificar si existe el nombre x
    
}
