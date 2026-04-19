public class CSimpleM {
    private
    int max=50;
    Mascota v[]=new Mascota[max+1];
    int ini,fin;

    public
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


    void adicionar (Mascota elem)
    {
	if (!esllena ())
	{
	    fin++;
	    v [fin] = elem;
	}
	else
	    System.out.println ("Cola Simple llena");
    }


    Mascota eliminar ()
    {
	Mascota elem= null;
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
	Mascota elem;
	if (esvacia ())
	    System.out.println ("Cola vacia");
	else
	{
	    System.out.println ("\n Datos de la Cola ");
	    CSimpleM aux = new CSimpleM ();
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


 /*    void llenar (int n)
    {
	int i;
	for (i = 1 ; i <= n ; i++){
		Mascota z = Mascota(Leer.)        //aqui se suponen que lees xd
        z.mostrar();
        adicionar(z);}
    }
*/


    void invertir ()
    {
	CSimpleM a = new CSimpleM ();
	CSimpleM b = new CSimpleM ();
	while (!esvacia ())
	{
	    while (nroelem () != 1)
		a.adicionar (eliminar ());
	    b.adicionar (eliminar());
	    while (!a.esvacia ())
		adicionar (a.eliminar ());
	}
	while (!b.esvacia ())
	    adicionar (b.eliminar ());

    }

    
    void vaciar (CSimpleM a)
    {
	while (!a.esvacia ())
	    adicionar(a.eliminar ());

    }
    
}
