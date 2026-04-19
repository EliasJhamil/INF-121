class CCircularN{
	private int max=50;
	private int ini,fin;
    private String v[]=new String[max+1];
	CCircularN ()
    {
		ini=fin=0;
    }


    int nroelem ()
    {
	return ((max + fin - ini) % max);
    }


    boolean esvacia ()
    {
	if (nroelem () == 0)
	    return (true);
	return (false);
    }


    boolean esllena ()
    {
	if (nroelem () == max - 1)
	    return (true);
	return (false);
    }


    void adicionar (String elem)
    {
	if (!esllena ())
	{

	    fin = (fin + 1) % max;
	    v [fin] = elem;
	}
	else
	    System.out.println ("Cola circular llena");
    }


    String eliminar ()
    {
		String elem = "";
		if (!esvacia ())
		{
			ini = (ini + 1) % max;
			elem = v [ini];
			if (nroelem () == 0)
			ini = fin = 0;
		}
		else
			System.out.println ("Cola circular vacia");
		return (elem);
	}


    void mostrar ()
    {
	String elem;
	if (esvacia ())
	    System.out.println ("Cola vacia xxx");
	else
	{
	    System.out.println ("\n Datos de la Cola ");
	    CCircularN aux = new CCircularN ();
	    while (!esvacia ())
	    {
		elem = eliminar ();
		aux.adicionar (elem);
		System.out.print(" "+elem);
	    }
	    while (!aux.esvacia ())
	    {
		elem = aux.eliminar ();

		adicionar (elem);
	    }
	}
	System.out.println();
    }


    void llenar (int n)
    {
	int i;
	for (i = 1 ; i <= n ; i++)
	{
	    String elem = "";
	    adicionar (elem);
	}
    }



    void invertir ()
    {
	CCircularN a = new CCircularN ();
	CCircularN b = new CCircularN ();
	while (!esvacia ())
	{
	    while (nroelem () != 1)
		a.adicionar (eliminar ());
	    b.adicionar (eliminar ());
	    while (!a.esvacia ())
		adicionar (a.eliminar ());
	}
	while (!b.esvacia ())
	    adicionar (b.eliminar ());

    }


    void vaciar (CCircularN a)
    {
	while (!a.esvacia ())
	    adicionar (a.eliminar ());

    }
}
