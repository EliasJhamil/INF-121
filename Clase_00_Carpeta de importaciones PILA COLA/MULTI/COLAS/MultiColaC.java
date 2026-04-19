public class MultiColaC{
private int nc;
    private CCircularC[] C=new CCircularC[50];
    
    MultiColaC()
    {
        nc=0;
        for (int i = 1; i < 49; i++) {
            C[i]=new CCircularC();
        }
    }

    public int getNc() {
        return nc;
    }

    public void setNc(int nc) {
        this.nc = nc;
    }
    int nroelem(int i)
    {
	return (C[i].nroelem());
    }

    boolean esvacia (int i)
    {
	if (C [i].esvacia ())
	    return true;
	return false;
    }


    boolean esllena (int i)
    {
	if (C [i].esllena ())
	    return true;
	return false;
    }
    
    void adicionar (int i, Carrito elem)
    {
	if (!C [i].esllena ())
	    C [i].adicionar (elem);
	else
	    System.out.print ("Cola " + i + " esta llena");
    }
    Carrito eliminar (int i)
    {
	Carrito e = null;
	if (!C [i].esvacia ())
	    e = C [i].eliminar ();
	else
	    System.out.print ("Pila " + i + " esta vacia");
	return e;
    }

    void mostrar ()
    {
	int i;
	for (i = 1 ; i <= nc ; i++)
	{
	    System.out.println ("\nCarritos Cola Circular " + i + " ");
	    C [i].mostrar ();
	}
    }

    void vaciar(int i, CCircularC a )
    {
    	C[i].vaciar(a);
    }
    void vaciar(int i , int j)
    {
        C[i].vaciar(C[j]);
    }

}