package com.onfu.fantasytale;

/**
 * Gestiona el estado global del jugador: Vida, Oro y Honor.
 * Valores estáticos para acceso desde cualquier Fragment.
 */
public class GameState {

    public static int vida = 100;
    public static int oro = 50;
    public static int honor = 0;

    /** Reinicia todos los recursos a sus valores iniciales */
    public static void reset() {
        vida = 100;
        oro = 50;
        honor = 0;
    }

    /**
     * Aplica los deltas de una decisión y devuelve true si el jugador sigue vivo.
     * @return false si vida <= 0 o oro <= 0 (muerte)
     */
    public static boolean aplicarDecision(int deltaVida, int deltaOro, int deltaHonor) {
        vida = Math.max(0, vida + deltaVida);
        oro = Math.max(0, oro + deltaOro);
        honor = Math.max(0, honor + deltaHonor);
        return vida > 0 && oro > 0;
    }

    /** Verifica si el jugador puede enfrentar el final */
    public static boolean puedeEnfrentarFinal() {
        return vida > 0 && oro > 0;
    }

    /** Causa de muerte */
    public static String getCausaMuerte() {
        if (vida <= 0) {
            return "Has caído en batalla. Tu cuerpo yace en el camino, y nadie recordará tu nombre.";
        } else if (oro <= 0) {
            return "Sin recursos, el hambre y el abandono te consumen. La aventura termina aquí.";
        }
        return "";
    }

    /** Determina el tipo de final según los recursos */
    public static int getTipoFinal() {
        if (vida <= 0) return -1;  // Muerte en batalla final
        if (oro <= 0) return -2;   // Abandonado sin recursos
        if (honor >= 22) return 1; // Final Feliz
        if (honor >= 14) return 2; // Final Bueno
        if (honor >= 7) return 3;  // Final Neutro
        return 4;                  // Final Oscuro
    }
}
