import java.net.Socket;

public class ArbolBP {
    private
    NodoOP raiz;

    public
    ArbolBP()
    {
        raiz=null;
    }

    public NodoOP getRaiz() {
        return raiz;
    }
    public void setRaiz(NodoOP raiz) {
        this.raiz = raiz;
    }
    
    // procesos recursivos

    public void crear(NodoOP r)
    {
        if (r!=null) {
            Practica px=new Practica();
            px.leer();
            r.setA(px);
            System.out.println(r.getA().getFecha());
            System.out.println("Nodo Izquierdo?? y/n");
            String resp=Leer.dato();
            if(resp.equals("y")){
                NodoOP nue=new NodoOP();
                r.setIzq(nue);
                crear(r.getIzq());
            }
        }
        System.out.println("Nodo Derecho?? y/n");
            String resp=Leer.dato();
            if(resp.equals("y")){
                NodoOP nue=new NodoOP();
                r.setDer(nue);
                crear(r.getDer());
            }
    }

    public void postorden(NodoOP r)
    {
        if (r!=null) {
            postorden(r.getIzq());
            postorden(r.getDer());
            r.getA().mostra();
        }
    }
    //preorde
    public void preorden(NodoOP r)
    {
        if (r!=null) {
            r.getA().mostra();
            preorden(r.getIzq());
            preorden(r.getDer());
            
        }
    }
    //inorden
    public void inorden(NodoOP r)
    {
        if (r!=null) {
            inorden(r.getIzq());
            r.getA().mostra();
            inorden(r.getDer());
            
        }
    }
    //contarnodos
    public int contarnodos(NodoOP r)
    {
        if (r!=null) {
            return contarnodos(r.getIzq())+contarnodos(r.getDer())+1;
        }
        else
        {
            return 0;
        }
    }
    //mostrar
    //verificar si existe el nombre x
}
