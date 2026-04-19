import java.util.Scanner;
public class CSimpleL
{
    private
    int max=60;
    char v[]=new char[max+1];
    int ini,fin;
	char letra;
	Scanner scanner=new Scanner(System.in);
	
	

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


    void adicionar (char elem)
    {
	if (!esllena ())
	{
	    fin++;
	    v [fin] = elem;
	}
	else
	    System.out.println ("Cola Simple llena");
    }


    char eliminar ()
    {
	char elem = ' ';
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
	char elem;
	if (esvacia ())
	    System.out.println ("Cola vacia");
	else
	{
	    System.out.println ("\n Datos de la Cola ");
	    CSimpleL aux = new CSimpleL ();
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


  /*   void llenar (int n)
    {
	int i;
	
	for (i = 1 ; i <= n ; i++)
		letra = scanner.next().charAt(0);
		
	}*/

    // importar la carpeta leer

    void invertir ()
    {
	CSimpleL a = new CSimpleL ();
	CSimpleL b = new CSimpleL ();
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


    void vaciar (CSimpleL a)
    {
	while (!a.esvacia ())
	    adicionar (a.eliminar ());

    }

}