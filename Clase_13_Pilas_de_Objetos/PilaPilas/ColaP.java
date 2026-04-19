public class ColaP
{
    private
    int max=50;
	int ini,fin;
    PilaP v[]=new PilaP[max+1];
    public
	ColaP ()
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


    
    void adicionar (PilaP elem)
    {
	if (!esllena ())
	{

	    fin = (fin + 1) % max;
	    v [fin] = elem;
	}
	else
	    System.out.println ("Cola circular llena");
    }


    PilaP eliminar ()
    {
		PilaP elem = null;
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
	PilaP elem;
	if (esvacia ())
	    System.out.println ("Cola vacia xxx");
	else
	{
	    System.out.println ("\n Datos de la Cola ");
	    ColaP aux = new ColaP ();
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
	    PilaP elem = null;
	    adicionar (elem);
	}
    }



    void invertir ()
    {
	ColaP a = new ColaP ();
	ColaP b = new ColaP ();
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


    void vaciar (ColaP a)
    {
	while (!a.esvacia ())
	    adicionar (a.eliminar ());

    }
}
