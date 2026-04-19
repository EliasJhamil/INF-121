public class MultiPilaM {
    private int np;
    private PilaM p[]=new PilaM[30];
    
    MultiPilaM()
    {
        for(int i=1;i<=29;i++)
            p[i]=new PilaM();
    }

    public int getNp() {
        return np;
    }

    public void setNp(int np) {
        this.np = np;
    }
    int nroelem(int i)
    {
	return (p[i].nroelem());
    }

    boolean esvacia (int i)
    {
	if (p [i].esvacia ())
	    return true;
	return false;
    }


    boolean esllena (int i)
    {
	if (p [i].esllena ())
	    return true;
	return false;
    }
    
    void adicionar (int i, Mascota elem)
    {
	if (!p [i].esllena ())
	    p [i].adicionar (elem);
	else
	    System.out.print ("Pila " + i + " esta llena");
    }
    Mascota eliminar (int i)
    {
	Mascota e = null;
	if (!p [i].esvacia ())
	    e = p [i].eliminar ();
	else
	    System.out.print ("Pila " + i + " esta vacia");
	return e;
    }

    void mostrar ()
    {
	int i;
	for (i = 1 ; i <= np ; i++)
	{
	    System.out.println ("\n\nMascotas Pila " + i + " ");
	    p [i].mostrar ();
	}
    }

    void vaciar(int i, PilaM a )
    {
    	p[i].vaciar(a);
    }
    void vaciar(int i , int j)
    {
        p[i].vaciar(p[j]);
    }
}



    

