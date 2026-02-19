package com.onfu.fantasytale;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;

/**
 * Actividad principal del juego.
 * Muestra la barra de recursos (Vida, Oro, Honor) y gestiona la navegación entre escenas.
 */
public class MainActivity extends AppCompatActivity {

    private static final String TAG = "FantasyTale";
    private static final String STATE_SCENE_ID = "state_scene_id";
    private static final String PREFS_NAME = "fantasytale_prefs";
    private static final String KEY_BEST_HONOR = "best_honor";

    private ViewGroup rootContainer;
    private TextView tvVida, tvOro, tvHonor;
    private int currentSceneId = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        hideSystemUi();

        rootContainer = findViewById(R.id.root_container);
        tvVida = findViewById(R.id.tv_vida);
        tvOro = findViewById(R.id.tv_oro);
        tvHonor = findViewById(R.id.tv_honor);

        // Resetear estado al iniciar nuevo episodio
        GameState.reset();

        if (savedInstanceState != null) {
            currentSceneId = savedInstanceState.getInt(STATE_SCENE_ID, 1);
            GameState.vida = savedInstanceState.getInt("vida", 100);
            GameState.oro = savedInstanceState.getInt("oro", 50);
            GameState.honor = savedInstanceState.getInt("honor", 0);
        }

        updateResourceBar();
        showScene(currentSceneId);
    }

    /** Muestra una escena con transición Fade */
    public void showScene(int sceneId) {
        currentSceneId = sceneId;
        updateResourceBar();

        StoryScene scene = StoryRepository.getScene(sceneId);
        if (scene == null) return;

        // Si es escena final, verificar recursos
        if (scene.isFinal()) {
            showFinalScreen();
            return;
        }

        Fragment fragment = StoryFragment.newInstance(sceneId);
        Transition transition = new Fade();
        transition.setDuration(280);
        TransitionManager.beginDelayedTransition(rootContainer, transition);

        Log.d(TAG, "Escena: " + sceneId + " | ❤️" + GameState.vida
                + " 💰" + GameState.oro + " ⭐" + GameState.honor);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.scene_container, fragment)
                .commitNow();
    }

    /** Procesa la elección del jugador */
    public void onChoiceSelected(boolean firstChoice) {
        StoryScene scene = StoryRepository.getScene(currentSceneId);
        if (scene == null || scene.isFinal()) return;

        int dVida, dOro, dHonor;
        int nextId;

        if (firstChoice) {
            dVida = scene.getDeltaVidaA();
            dOro = scene.getDeltaOroA();
            dHonor = scene.getDeltaHonorA();
            nextId = scene.getNextIdA();
        } else {
            dVida = scene.getDeltaVidaB();
            dOro = scene.getDeltaOroB();
            dHonor = scene.getDeltaHonorB();
            nextId = scene.getNextIdB();
        }

        boolean alive = GameState.aplicarDecision(dVida, dOro, dHonor);
        updateResourceBar();

        if (!alive) {
            // Jugador murió
            showGameOver();
            return;
        }

        showScene(nextId);
    }

    /** Muestra la pantalla de Game Over */
    private void showGameOver() {
        Fragment fragment = new GameOverFragment();
        Transition transition = new Fade();
        transition.setDuration(400);
        TransitionManager.beginDelayedTransition(rootContainer, transition);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.scene_container, fragment)
                .commitNow();
    }

    /** Verifica recursos y muestra el final correspondiente */
    private void showFinalScreen() {
        // Guardar mejor honor
        saveBestHonor();

        int tipo = GameState.getTipoFinal();
        Fragment fragment;

        switch (tipo) {
            case -1: // Muerte en batalla final
            case -2: // Sin recursos
                fragment = new GameOverFragment();
                break;
            case 1: // Final Feliz (honor >= 13)
                fragment = new FinalHappyFragment();
                break;
            case 2: // Final Bueno (honor 8-12)
                fragment = new FinalGoodFragment();
                break;
            case 3: // Final Neutro (honor 4-7)
                fragment = new FinalNeutralFragment();
                break;
            default: // Final Oscuro (honor 0-3)
                fragment = new FinalDarkFragment();
                break;
        }

        Transition transition = new Fade();
        transition.setDuration(500);
        TransitionManager.beginDelayedTransition(rootContainer, transition);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.scene_container, fragment)
                .commitNow();
    }

    /** Reinicia el juego desde escena 1 */
    public void restartGame() {
        GameState.reset();
        currentSceneId = 1;
        showScene(1);
    }

    /** Actualiza la barra superior de recursos */
    public void updateResourceBar() {
        tvVida.setText(String.valueOf(GameState.vida));
        tvOro.setText(String.valueOf(GameState.oro));
        tvHonor.setText(String.valueOf(GameState.honor));
    }

    /** Guarda el mejor honor en SharedPreferences */
    private void saveBestHonor() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        int bestHonor = prefs.getInt(KEY_BEST_HONOR, 0);
        if (GameState.honor > bestHonor) {
            prefs.edit().putInt(KEY_BEST_HONOR, GameState.honor).apply();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_SCENE_ID, currentSceneId);
        outState.putInt("vida", GameState.vida);
        outState.putInt("oro", GameState.oro);
        outState.putInt("honor", GameState.honor);
    }

    @Override
    protected void onResume() {
        super.onResume();
        hideSystemUi();
        MusicManager.getInstance().resume();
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
        if (isFinishing()) {
            MusicManager.getInstance().pause();
        }
    }
}
