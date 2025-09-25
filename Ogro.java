public class Ogro extends Personaje{
    private String devorar;

    public Ogro(String nombre, String habilidad, String devorar ){
        super(nombre, habilidad);
        this.devorar = devorar;
    }

    public String getDevorar() {
        return devorar;
    }

    public void setDevorar(String devorar) {
        this.devorar = devorar;
    }

    @Override
    public void mostrarInformacionPersonaje(){
        super.mostrarInformacionPersonaje();
        System.out.println("El personaje devora cuando:" + getDevorar());
    }

    @Override
    public void superPoder(){
        System.out.println("El super poder es la Invisibilidad");
    }
}
