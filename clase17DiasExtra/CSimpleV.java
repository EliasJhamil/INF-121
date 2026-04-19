public class CSimpleV {
    private int max=15;
    private Vacunador v[]=new Vacunador[max+1];
    private int ini,fin;
    
    CSimpleV()
    {
        ini=fin=0;
    }
    boolean esvacia ()
    {
	if (ini == 0 && fin == 0)
	    return (true);
	return (false);
    }
    boolean esllena ()
    {
	if (fin == max)
	    return (true);
	return (false);
    }
    int nroelem ()
    {
	return (fin - ini);
    }
    void adicionar (Vacunador elem)
    {
	if (!esllena ())
	{
	    fin++;
	    v [fin] = elem;
	}
	else
	    System.out.println ("Cola Simple llena");
    }
    Vacunador eliminar ()
    {
	Vacunador elem = null;
	if (!esvacia ())
	{
	    ini++;
	    elem = v [ini];
	    if (ini == fin)
		ini = fin = 0;
	}
	else
	    System.out.println ("Cola Simple vacia");
	return (elem);
    }
    void mostrar ()
    {
	Vacunador elem;
	if (esvacia ())
	    System.out.println ("Cola vacia");
	else
	{
	    System.out.println("\n Vacunadors de la Cola ");
	    CSimpleV aux = new CSimpleV ();
	    while (!esvacia ())
	    {
		elem = eliminar ();
		aux.adicionar (elem);
		elem.mostrar();
	    }
	    while (!aux.esvacia ())
	    {
		elem = aux.eliminar ();
		adicionar (elem);
	    }
	}
    }
    // void llenar (int n)
    // {
	// int i;
	// for (i = 1 ; i <= n ; i++)
	//     adicionar (Leer.dato ());
    // }
    void vaciar (CSimpleV a)
    {
	while (!a.esvacia ())
	    adicionar (a.eliminar ());
    }
}