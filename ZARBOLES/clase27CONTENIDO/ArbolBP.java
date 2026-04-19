public class ArbolBP {
    private
    NodoP raiz;

    public
    ArbolBP()
    {
        raiz=null;
    }


    public NodoP getRaiz() {
        return raiz;
    }
    public void setRaiz(NodoP raiz) {
        this.raiz = raiz;
    }
    //+++++++++++++++++++++++++++++++++++

    public void crear()
    {
        CCircularNP niv=new CCircularNP();
        CCircularNP desc=new CCircularNP();

        setRaiz(new NodoP()); //la raiz;
        Pronostico px=new Pronostico();
        px.leer();
        getRaiz().setA(px);

        niv.adicionar(getRaiz());
        while (!niv.esvacia()) {
            while (!niv.esvacia()) {
                NodoP r=niv.eliminar();
                //+++++++++++++++++++++++++++++++++++++++
                System.out.println(r.getA().getFecha()+" Tendra izq? Y/N");
                String resp=Leer.dato();
                if (resp.equals("Y")) {
                    NodoP nue=new NodoP();
                    r.setIzq(nue);
                    Pronostico py=new Pronostico();
                    py.leer();
                    nue.setA(py);
                    desc.adicionar(r.getIzq());
                }
                //+++++++++++++++++++++++++++++++++++++++
                System.out.println(r.getA().getFecha()+" Tendra der? Y/N");
                String respd=Leer.dato();
                if (respd.equals("Y")) {
                    NodoP nue=new NodoP();
                    r.setDer(nue);
                    Pronostico py=new Pronostico();
                    py.leer();
                    nue.setA(py);
                    desc.adicionar(r.getDer());
                }
            }
            niv.vaciar(desc);
        }
    }
    public void niveles()
    {
        int c=0;
        CCircularNP niv = new CCircularNP();
        CCircularNP desc = new CCircularNP();
        niv.adicionar(getRaiz());
        while (!niv.esvacia()) {
            System.out.println("\nNIVEL >>>>>"+c);
            while (!niv.esvacia()) {
                NodoP r=niv.eliminar();
                r.getA().mostrar();
                if (r.getIzq()!=null) {
                    desc.adicionar(r.getIzq());
                }
                if (r.getDer()!=null) {
                    desc.adicionar(r.getDer());
                }
            }
            niv.vaciar(desc);
            c++;
        }

    }

    public int hojas()
    {   CCircularNP niv=new CCircularNP();
        CCircularNP desc=new CCircularNP();
        int h=0;
        niv.adicionar(getRaiz());
        while (!niv.esvacia())
        { 
            while(!niv.esvacia())
            {
                NodoP w=niv.eliminar();  // w es la variable que recorre
                if(w.getIzq()==null && w.getDer()==null)
                {   System.out.println(w.getA().getFecha()); h=h+1;}
                          
                if(w.getIzq()!=null)
                    desc.adicionar(w.getIzq());
                if(w.getDer()!=null)
                    desc.adicionar(w.getDer());
            }
        niv.vaciar(desc);
        }  
        return h;
    }
    
    public void fechaX(String X){
        CCircularNP niv=new CCircularNP();
        CCircularNP desc=new CCircularNP();
        niv.adicionar(getRaiz());
        while(!niv.esvacia()) {
            while(!niv.esvacia()) {
                NodoP r=niv.eliminar();
                if(r.getA().getFecha().equalsIgnoreCase(X)){
                    subarbol(r);
                }
                if(r.getIzq()!=null) {
                    desc.adicionar(r.getIzq());
                }
                if(r.getDer()!=null) {
                    desc.adicionar(r.getDer());
                }
            }
            niv.vaciar(desc);
        }
    }
    public void subarbol(NodoP ra)
    {
        CCircularNP niv=new CCircularNP();
        CCircularNP desc=new CCircularNP();
        niv.adicionar(ra);
        while(!niv.esvacia())
        {
            while(!niv.esvacia())
            {
                NodoP r=niv.eliminar();
                r.getA().mostrar();
                if(r.getIzq()!=null)
                    desc.adicionar(r.getIzq());
                if(r.getDer()!=null)
                    desc.adicionar(r.getDer());
            }
            niv.vaciar(desc);
        }
    }
}
