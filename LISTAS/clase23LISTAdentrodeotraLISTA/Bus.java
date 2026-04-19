public class Bus {
    int placa;
    String marca;
    public 
    Bus(int a, String b)
    {
        placa = a;
        marca = b;
    }
    public String getMarca() {
        return marca;
    }
    public int getPlaca() {
        return placa;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public void setPlaca(int placa) {
        this.placa = placa;
    }
    void mostrar()
    {
        System.out.println(placa+" "+marca);
    }
    
}
