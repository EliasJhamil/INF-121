public class CCircularD {
    private int max=50;
	private int ini,fin;
    private Dueno v[]=new Dueno[max+1];
	CCircularD ()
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


    
    void adicionar (Dueno elem)
    {
	if (!esllena ())
	{

	    fin = (fin + 1) % max;
	    v [fin] = elem;
	}
	else
	    System.out.println ("Cola circular llena");
		
    }


    Dueno eliminar ()
    {
		Dueno elem = null;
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
	Dueno elem;
	if (esvacia ())
	    System.out.println ("Cola vacia xxx");
	else
	{
	    System.out.println ("\n Datos de la Cola ");
	    CCircularD aux = new CCircularD ();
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
    void llenar (int n)
    {
	int i;
	for (i = 1 ; i <= n ; i++)
	{
	    Dueno elem = null;
	    adicionar (elem);
	}
    }



    void invertir ()
    {
	CCircularD a = new CCircularD ();
	CCircularD b = new CCircularD ();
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


    void vaciar (CCircularD a)
    {
	while (!a.esvacia ())
	    adicionar (a.eliminar ());
    }
}

   