public class Pausado implements Estado {

    private final ReproductorMusica reproductor;

    public Pausado(ReproductorMusica reproductor) {
        this.reproductor = reproductor;
    }

    @Override
    public void reproducir() {
        System.out.println("Reanudando desde pausa");
        reproductor.cambiarEstado(reproductor.obtenerReproduciendo());
    }

    @Override
    public void pausar() {
        System.out.println("El reproductor ya está en pausa.");
    }

    @Override
    public void detener() {
        System.out.println("Deteniendo");
        reproductor.cambiarEstado(reproductor.obtenerDetenido());
    }

    @Override
    public void avanzar() {
        System.out.println("Siguiente pista (se mantiene en pausa)");
        // Permanece en Pausado
    }
}