package com.onfu.fantasytale;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaPlayer;

/**
 * Singleton que gestiona la música de fondo del juego.
 * La canción se reproduce en bucle infinito.
 * El volumen se guarda en SharedPreferences para persistir entre sesiones.
 */
public class MusicManager {

    private static MusicManager instance;
    private MediaPlayer mediaPlayer;
    private float volume = 0.5f; // 0.0 – 1.0
    private boolean muted = false;

    private static final String PREFS_NAME = "fantasytale_prefs";
    private static final String KEY_VOLUME = "music_volume";
    private static final String KEY_MUTED = "music_muted";

    private MusicManager() {}

    public static synchronized MusicManager getInstance() {
        if (instance == null) {
            instance = new MusicManager();
        }
        return instance;
    }

    /**
     * Inicia la música si aún no está sonando.
     * Llama esto en onCreate() del menú.
     */
    public void start(Context context) {
        // Cargar preferencias
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        volume = prefs.getFloat(KEY_VOLUME, 0.5f);
        muted = prefs.getBoolean(KEY_MUTED, false);

        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(context.getApplicationContext(), R.raw.bg_music);
            if (mediaPlayer == null) return; // archivo no encontrado
            mediaPlayer.setLooping(true);
            applyVolume();
            mediaPlayer.start();
        } else if (!mediaPlayer.isPlaying()) {
            mediaPlayer.start();
        }
    }

    /** Pausa la música (para onPause de la última activity visible). */
    public void pause() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
    }

    /** Reanuda la música (para onResume). */
    public void resume() {
        if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
            mediaPlayer.start();
        }
    }

    /** Libera recursos. Llamar solo al cerrar la app completamente. */
    public void release() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    // ─── Volumen ──────────────────────────────────────────────────

    public float getVolume() {
        return volume;
    }

    public boolean isMuted() {
        return muted;
    }

    /** Mute / unmute toggle. */
    public void toggleMute(Context context) {
        muted = !muted;
        applyVolume();
        savePrefs(context);
    }

    /** Establece el volumen (0.0 – 1.0). */
    public void setVolume(Context context, float vol) {
        volume = Math.max(0f, Math.min(1f, vol));
        muted = false;
        applyVolume();
        savePrefs(context);
    }

    private void applyVolume() {
        if (mediaPlayer != null) {
            float v = muted ? 0f : volume;
            mediaPlayer.setVolume(v, v);
        }
    }

    private void savePrefs(Context context) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putFloat(KEY_VOLUME, volume)
                .putBoolean(KEY_MUTED, muted)
                .apply();
    }
}
