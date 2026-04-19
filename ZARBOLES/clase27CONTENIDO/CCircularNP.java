public class CCircularNP
{
    private 
    int max=30;
    NodoP v[] = new NodoP[max+1];
    int ini,fin;
    public
    CCircularNP()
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


    void adicionar (NodoP elem)
    {
	if (!esllena ())
	{

	    fin = (fin + 1) % max;
	    v [fin] = elem;
	}
	else
	    System.out.println ("Cola circular llena");
    }


    NodoP eliminar ()
    {
	NodoP elem = null ;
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
	NodoP elem;
	if (esvacia ())
	    System.out.println ("Cola vacia xxx");
	else
	{
	    System.out.println ("\n Datos de la Cola ");
	    CCircularNP aux = new CCircularNP ();
	    while (!esvacia ())
	    {
		elem = eliminar ();
		aux.adicionar (elem);
		System.out.print (" " + elem);
	    }
	    while (!aux.esvacia ())
	    {
		elem = aux.eliminar ();

		adicionar (elem);
	    }
	}
    }


    /*void ordenar ()
    {
	CCircularNP a = new CCircularNP ();
	CCircularNP b = new CCircularNP ();
	NodoP m, elem;
	while (!esvacia ())
	{
	    m = eliminar ();

	    while (!esvacia ())
	    {
		elem = eliminar ();
		if (m > elem)
		{
		    a.adicionar (m);
		    m = elem;
		}
		else
		    a.adicionar (elem);
	    }
	    b.adicionar (m);
	    while (!a.esvacia ())
		adicionar (a.eliminar ());

	}
	while (!b.esvacia ())
	    adicionar (b.eliminar ());

    }

*/
    void invertir ()
    {
	CCircularNP a = new CCircularNP ();
	CCircularNP b = new CCircularNP ();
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


    void vaciar (CCircularNP a)
    {
	while (!a.esvacia ())
	    adicionar (a.eliminar ());

    }

}