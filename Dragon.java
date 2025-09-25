public class Dragon extends Personaje{
    private String votaFuego;

    public Dragon( String nombre, String habilidad, String votaFuego){
        super(nombre, habilidad);
        this.votaFuego = votaFuego;
    }

    public String getVotaFuego() {
        return votaFuego;
    }
    public void setVotaFuego(String votaFuego) {
        this.votaFuego = votaFuego;
    }

    @Override
    public void mostrarInformacionPersonaje(){
       super.mostrarInformacionPersonaje();
       System.out.println("El personaje vota fuego cuando:" + getVotaFuego());
    }

    @Override
    public void superPoder(){
        System.out.println("El super poder es la inteligencia");
    }
}
