public class main {
    //TENEMOS QUE TENER EN CUENTA QUE ESTE ARBOL TRABAJA POR NIVELES POR ESO ES TAN IMPORTANTE OBTNER LA POSICION AL MOMENT DE 
    //PREGUNTAR Y/N Y EN PALABRAS RESUMIDAS ESTE ARBOL TRABAJA NIVEL POR NIVEL Y SE CREAN LOS NODOS NIVEL POR NIVEL.
    public static void main(String[] args) {
        ArbolBP A=new ArbolBP();
        A.crear();
        A.niveles();
        System.out.println("HOJAS2");
        System.out.println(A.hojas());
        
    }
    
}
