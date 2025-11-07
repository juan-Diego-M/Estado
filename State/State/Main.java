public class Main {
    public static void main(String[] args) {
        ReproductorMusica mp3 = new ReproductorMusica();
        mp3.reproducir(); // Detenido -> Reproduciendo
        mp3.pausar();     // Reproduciendo -> Pausado
        mp3.avanzar();    // Sigue Pausado, cambia de pista
        mp3.reproducir(); // Pausado -> Reproduciendo
        mp3.detener();    // Reproduciendo -> Detenido
        mp3.avanzar();    // Detenido -> Reproduciendo
    }
}