public class Reproduciendo implements Estado {

    private final ReproductorMusica reproductor;

    public Reproduciendo(ReproductorMusica reproductor) {
        this.reproductor = reproductor;
    }

    @Override
    public void reproducir() {
        System.out.println("Ya se está reproduciendo.");
    }

    @Override
    public void pausar() {
        System.out.println("Pausando");
        reproductor.cambiarEstado(reproductor.obtenerPausado());
    }

    @Override
    public void detener() {
        System.out.println("Deteniendo");
        reproductor.cambiarEstado(reproductor.obtenerDetenido());
    }

    @Override
    public void avanzar() {
        System.out.println("Siguiente pista");
        // Permanece en Reproduciendo
    }
}