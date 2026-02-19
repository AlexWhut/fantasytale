package com.onfu.fantasytale;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

/**
 * Pantalla principal del juego con selección de episodios.
 * Muestra el mejor honor conseguido con SharedPreferences.
 */
public class MenuActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "fantasytale_prefs";
    private static final String KEY_BEST_HONOR = "best_honor";
    private TextView tvBestHonor;
    private ImageView btnVolume;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        hideSystemUi();

        tvBestHonor = findViewById(R.id.tv_best_honor);
        btnVolume = findViewById(R.id.btn_volume);

        // Iniciar música de fondo
        MusicManager.getInstance().start(this);
        updateVolumeIcon();

        // Botón Volumen — click = mute/unmute, long click = slider
        btnVolume.setOnClickListener(v -> {
            MusicManager.getInstance().toggleMute(this);
            updateVolumeIcon();
        });

        btnVolume.setOnLongClickListener(v -> {
            showVolumeDialog();
            return true;
        });

        // Botón Episodio 1 - Inicia la historia
        findViewById(R.id.btn_episode_1).setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, MainActivity.class);
            startActivity(intent);
        });

        // Botón Episodio 2 - Próximamente
        findViewById(R.id.btn_episode_2).setOnClickListener(v ->
                Toast.makeText(this, "Próximamente...", Toast.LENGTH_SHORT).show());

        // Botón Episodio 3 - Próximamente
        findViewById(R.id.btn_episode_3).setOnClickListener(v ->
                Toast.makeText(this, "Próximamente...", Toast.LENGTH_SHORT).show());

        // Botón Créditos
        findViewById(R.id.btn_credits).setOnClickListener(v -> showCreditsDialog());
    }

    @Override
    protected void onResume() {
        super.onResume();
        hideSystemUi();
        loadBestHonor();
        MusicManager.getInstance().resume();
        updateVolumeIcon();
    }

    private void hideSystemUi() {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        WindowInsetsControllerCompat controller =
                new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        controller.setSystemBarsBehavior(
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
        controller.hide(WindowInsetsCompat.Type.systemBars());
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Solo pausar si no vamos a otra activity de la app
        if (isFinishing()) {
            MusicManager.getInstance().pause();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (isFinishing()) {
            MusicManager.getInstance().release();
        }
    }

    /** Carga y muestra el mejor honor desde SharedPreferences */
    private void loadBestHonor() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        int bestHonor = prefs.getInt(KEY_BEST_HONOR, 0);

        if (bestHonor > 0) {
            tvBestHonor.setVisibility(View.VISIBLE);
            tvBestHonor.setText("🏆 Mejor Honor: ⭐ " + bestHonor);
        } else {
            tvBestHonor.setVisibility(View.GONE);
        }
    }

    /** Muestra el diálogo de créditos con layout medieval personalizado */
    private void showCreditsDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_credits, null);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(dialogView)
                .setPositiveButton("✦ Cerrar ✦", null)
                .create();

        // Fondo transparente para que el layout medieval sea visible sin bordes blancos
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.show();

        // Estilo del botón de cierre
        dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setTextColor(0xFFB8860B);
    }

    /** Actualiza el icono de volumen según el estado de mute */
    private void updateVolumeIcon() {
        if (MusicManager.getInstance().isMuted()) {
            btnVolume.setImageResource(android.R.drawable.ic_lock_silent_mode);
            btnVolume.setAlpha(0.5f);
        } else {
            btnVolume.setImageResource(android.R.drawable.ic_lock_silent_mode_off);
            btnVolume.setAlpha(1f);
        }
    }

    /** Diálogo con SeekBar para ajustar el volumen */
    private void showVolumeDialog() {
        SeekBar seekBar = new SeekBar(this);
        seekBar.setMax(100);
        seekBar.setProgress((int) (MusicManager.getInstance().getVolume() * 100));
        seekBar.setPadding(48, 24, 48, 24);

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar sb, int progress, boolean fromUser) {
                if (fromUser) {
                    MusicManager.getInstance().setVolume(MenuActivity.this, progress / 100f);
                    updateVolumeIcon();
                }
            }
            @Override public void onStartTrackingTouch(SeekBar sb) {}
            @Override public void onStopTrackingTouch(SeekBar sb) {}
        });

        new AlertDialog.Builder(this)
                .setTitle("🎵 Volumen")
                .setView(seekBar)
                .setPositiveButton("Cerrar", null)
                .show();
    }
}
