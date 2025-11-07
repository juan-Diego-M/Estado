public class ReproductorMusica {

    private final Estado modoDetenido;
    private final Estado modoPausado;
    private final Estado modoEnReproduccion;

    private Estado estadoActual;

    public ReproductorMusica() {
        this.modoDetenido = new Detenido(this);
        this.modoPausado = new Pausado(this);
        this.modoEnReproduccion = new Reproduciendo(this);
        this.estadoActual = modoDetenido; // Estado inicial
    }

    void cambiarEstado(Estado nuevoEstado) { this.estadoActual = nuevoEstado; }

    Estado obtenerDetenido() { return modoDetenido; }
    Estado obtenerPausado() { return modoPausado; }
    Estado obtenerReproduciendo() { return modoEnReproduccion; }

    public void reproducir() { estadoActual.reproducir(); }
    public void pausar() { estadoActual.pausar(); }
    public void detener() { estadoActual.detener(); }
    public void avanzar() { estadoActual.avanzar(); }
}