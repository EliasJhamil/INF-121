public class ArbolBBE {
    private
    NodoE raiz;
    public
    ArbolBBE()
    {
        raiz=null;
    }

    public NodoE getRaiz() {
        return raiz;
    }
    public void setRaiz(NodoE raiz) {
        this.raiz = raiz;
    }
    

    public void agrega(String a,int x)
    {
        if (getRaiz()==null) {
            setRaiz(new NodoE());
            getRaiz().setNombre(a);
            getRaiz().setNota(x);
        }
        else
        {
            NodoE r=getRaiz();
            while (r!=null) {
                if (x>r.getNota()) {
                    if (r.getDer()!=null) {
                        r=r.getDer();
                    }
                    else{
                        r.setDer(new NodoE());
                        r.getDer().setNombre(a);
                        r.getDer().setNota(x);
                        r=null;  //para que rompa el ciclo
                    }
                }
                else{
                    if (x<r.getNota()) {
                        if (r.getIzq()!=null) {
                            r=r.getIzq();
                        }
                        else{
                            r.setIzq(new NodoE());
                            r.getIzq().setNombre(a);
                            r.getIzq().setNota(x);

                            r=null;
                        }
                    }
                    else{
                        System.out.println("YA EXISTE NOTA");
                        r=null;
                    }
                }
            }
        }
    }

    public void crear(int n)
    {
        for(int i=1;i<=n;i++)
        {
            String nom=Leer.dato();
            int not=Leer.datoInt();
            agrega(nom, not);
        }
    }
    public static void inorder(NodoE r)
    {
        if(r!=null)
        {
            inorder(r.getIzq());
            System.out.println(r.getNombre()+" "+r.getNota());
            inorder(r.getDer());
        }
    }
}
