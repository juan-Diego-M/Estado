public class Detenido implements Estado {

    private final ReproductorMusica reproductor;

    public Detenido(ReproductorMusica reproductor) {
        this.reproductor = reproductor;
    }

    @Override
    public void reproducir() {
        System.out.println("Iniciando reproducción");
        reproductor.cambiarEstado(reproductor.obtenerReproduciendo());
    }

    @Override
    public void pausar() {
        System.out.println("No se puede pausar: está detenido.");
    }

    @Override
    public void detener() {
        System.out.println("Ya estaba detenido.");
    }

    @Override
    public void avanzar() {
        System.out.println("Saltar pista y reproducir.");
        reproductor.cambiarEstado(reproductor.obtenerReproduciendo());
    }
}