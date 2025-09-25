public class Personaje {
    private String nombre;
    private String habilidad;

    public Personaje(String nombre, String habilidad){
        this.nombre = nombre;
        this.habilidad = habilidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getHabilidad() {
        return habilidad;
    }

    public void setHabilidad(String habilidad) {
        this.habilidad = habilidad;
    }

    public void mostrarInformacionPersonaje(){
        System.out.println("El nombre del personaje es:" + getNombre());
        System.out.println("La habilidad del perosnaje es:" + getHabilidad());
    }

    public void superPoder(){
        System.out.println("El super poder es la fuerza:");
    }
}
