package app.AudioManager;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

/**
 * Clase para gestionar la reproducción y control de archivos de audio WAV en la
 * aplicación TennisFantasy. Permite cargar, reproducir, detener y cambiar
 * pistas de audio, así como ajustar el volumen.
 */
public class SoundPlayer {

    /**
     * Clip de audio utilizado para reproducir el sonido.
     */
    private Clip clip;

    /**
     * Control de volumen para ajustar el nivel de ganancia del audio.
     */
    private FloatControl volumeControl;

    /**
     * Indica si el audio se reproduce en bucle continuo.
     */
    private boolean isLooping = false;

    /**
     * Carga y reproduce una nueva pista de sonido, deteniendo cualquier
     * reproducción actual.
     *
     * @param soundFilePath la ruta del archivo WAV a reproducir
     */
    public void changeSound(String soundFilePath) {
        stop();
        loadSound(soundFilePath);
        play(isLooping);
    }

    /**
     * Carga un archivo de sonido WAV en el clip de audio.
     *
     * @param soundFilePath la ruta del archivo WAV a cargar
     */
    public void loadSound(String soundFilePath) {
        try {
            File soundFile = new File(soundFilePath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            clip = AudioSystem.getClip();
            clip.open(audioStream);

            if (clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
                volumeControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            }
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Error al cargar sonido: " + e.getMessage());
        }
    }

    /**
     * Reproduce el clip de audio cargado, con opción de bucle continuo.
     *
     * @param loop indica si el audio debe reproducirse en bucle continuo
     */
    public void play(boolean loop) {
        if (clip != null) {
            isLooping = loop;
            clip.setFramePosition(0);
            if (loop) {
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            } else {
                clip.start();
            }
        }
    }

    /**
     * Detiene la reproducción del clip de audio actual y lo cierra.
     */
    public void stop() {
        if (clip != null) {
            if (clip.isRunning()) {
                clip.stop();
            }
            clip.close();
        }
    }

    /**
     * Ajusta el volumen del clip de audio.
     *
     * @param volumeDB el nivel de volumen en decibelios
     */
    public void setVolume(float volumeDB) {
        if (volumeControl != null) {
            volumeControl.setValue(volumeDB);
        }
    }
}

