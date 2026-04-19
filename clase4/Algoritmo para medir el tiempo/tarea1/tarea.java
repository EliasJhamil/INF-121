import java.util.Random;

public class tarea {
    public static void main(String[] args){
        long tiempoInicio, tiempoFin, tiempoTotal;
        tiempoInicio = System.currentTimeMillis();
        
        int n,m;
        n=10;
        m=0;
        Random ra=new Random();
        for(int i=1;i<=n*10;i++){
            int numeroaleatorio = ra.nextInt();
            if(m<numeroaleatorio)
            {
                m=numeroaleatorio;
            }
            System.out.println(m);     
        }
System.out.println("El ramdom mayor es >> "+m);
        tiempoFin = System.currentTimeMillis();
        tiempoTotal = tiempoFin - tiempoInicio;
        System.out.println("Tiempo de proceso: "+tiempoTotal);
    }
}
