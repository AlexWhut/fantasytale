package com.onfu.fantasytale;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Vista de partículas mágicas flotantes.
 * Color configurable por escena. Las partículas suben suavemente con drift lateral.
 */
public class ParticleView extends View {

    private static final int PARTICLE_COUNT = 28;
    private static final long FRAME_MS = 40; // ~25fps suave

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Random rnd = new Random();
    private final List<Particle> particles = new ArrayList<>();

    private int baseColor = Color.argb(180, 255, 215, 100); // dorado por defecto
    private boolean running = false;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable ticker = new Runnable() {
        @Override
        public void run() {
            if (!running) return;
            update();
            invalidate();
            handler.postDelayed(this, FRAME_MS);
        }
    };

    public ParticleView(Context context) {
        super(context);
        init();
    }

    public ParticleView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public ParticleView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        setLayerType(LAYER_TYPE_HARDWARE, null);
    }

    /** Cambia el color base de las partículas. Llama antes de startParticles(). */
    public void setParticleColor(int color) {
        this.baseColor = color;
    }

    /** Inicia la animación de partículas. */
    public void startParticles() {
        particles.clear();
        // Las partículas se inicializan en posiciones aleatorias (no solo en el fondo)
        // para que ya se vean al entrar a la escena.
        for (int i = 0; i < PARTICLE_COUNT; i++) {
            particles.add(newParticle(true));
        }
        running = true;
        handler.post(ticker);
    }

    /** Detiene la animación y limpia. */
    public void stopParticles() {
        running = false;
        handler.removeCallbacks(ticker);
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopParticles();
    }

    private void update() {
        int w = getWidth();
        int h = getHeight();
        if (w == 0 || h == 0) return;

        for (int i = 0; i < particles.size(); i++) {
            Particle p = particles.get(i);
            p.y -= p.vy;
            p.x += p.vx;
            p.life -= 1;

            // Oscilación lateral suave
            p.x += (float) Math.sin(p.y * 0.03 + p.phase) * 0.6f;

            // Fade in/out según vida
            float ratio = (float) p.life / (float) p.maxLife;
            // fade in primeros 20%, fade out últimos 30%
            float alpha;
            if (ratio > 0.8f) {
                alpha = (1f - ratio) / 0.2f;
            } else if (ratio < 0.3f) {
                alpha = ratio / 0.3f;
            } else {
                alpha = 1f;
            }
            p.currentAlpha = (int) (p.maxAlpha * alpha);

            if (p.life <= 0 || p.y < -p.radius || p.x < -p.radius || p.x > w + p.radius) {
                particles.set(i, newParticle(false));
            }
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (Particle p : particles) {
            int r = Color.red(baseColor);
            int g = Color.green(baseColor);
            int b = Color.blue(baseColor);

            // Partículas más pequeñas son ligeramente más claras
            float bright = 1f + (1f - p.radius / 14f) * 0.3f;
            int fr = Math.min(255, (int)(r * bright));
            int fg = Math.min(255, (int)(g * bright));
            int fb = Math.min(255, (int)(b * bright));

            paint.setColor(Color.argb(p.currentAlpha, fr, fg, fb));

            // Halo suave (sombra difusa)
            paint.setShadowLayer(p.radius * 1.8f, 0, 0,
                    Color.argb(p.currentAlpha / 3, fr, fg, fb));

            canvas.drawCircle(p.x, p.y, p.radius, paint);
        }
    }

    private Particle newParticle(boolean scattered) {
        int w = Math.max(getWidth(), 100);
        int h = Math.max(getHeight(), 100);

        Particle p = new Particle();
        p.x = rnd.nextFloat() * w;
        // Spawn across the full height so particles cover ~80% of the view
        p.y = rnd.nextFloat() * h;
        p.radius = 2f + rnd.nextFloat() * 12f;
        p.vy = 0.4f + rnd.nextFloat() * 1.2f;               // velocidad vertical (suave)
        p.vx = (rnd.nextFloat() - 0.5f) * 0.6f;            // deriva horizontal
        p.phase = rnd.nextFloat() * (float) Math.PI * 2f;   // fase de oscilación
        p.maxAlpha = 80 + rnd.nextInt(120);                  // 80-200 (semitransparente)
        p.maxLife = 140 + rnd.nextInt(180);                  // viven más → cubren más pantalla
        p.life = scattered ? rnd.nextInt(p.maxLife) : p.maxLife;
        p.currentAlpha = 0;
        return p;
    }

    private static class Particle {
        float x, y, radius, vy, vx, phase;
        int maxAlpha, currentAlpha, life, maxLife;
    }

    // ─── Paleta de colores por escena ────────────────────────────────────────

    /** Devuelve el color de partículas para un background asset dado. */
    public static int colorForBackground(String bg) {
        if (bg == null) return Color.argb(180, 255, 215, 100);
        switch (bg) {
            case "bg_village":          return Color.argb(200, 255, 200, 80);   // ámbar cálido
            case "bg_road":             return Color.argb(180, 160, 200, 255);  // azul viajero
            case "bg_river":            return Color.argb(200, 80, 200, 255);   // cian agua
            case "bg_forest":           return Color.argb(200, 100, 230, 130);  // verde bosque
            case "bg_tavern":           return Color.argb(200, 255, 160, 60);   // naranja fogón
            case "bg_dungeon":          return Color.argb(200, 160, 80, 255);   // violeta oscuro
            case "bg_dragon_lair":      return Color.argb(200, 255, 80, 40);    // rojo fuego
            case "bg_throne_room":      return Color.argb(200, 255, 215, 0);    // dorado real
            case "bg_burning_village":  return Color.argb(200, 255, 100, 30);   // naranja llamas
            case "bg_dark_forest":      return Color.argb(200, 130, 60, 255);   // púrpura magia
            case "bg_bridge":           return Color.argb(180, 180, 200, 220);  // gris niebla
            case "bg_final_sunset":     return Color.argb(200, 255, 170, 100);  // rosa atardecer
            default:                    return Color.argb(180, 255, 215, 100);  // dorado genérico
        }
    }
}
