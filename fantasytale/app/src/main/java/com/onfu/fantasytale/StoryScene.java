package com.onfu.fantasytale;

/**
 * Modelo de datos para una escena de la historia.
 * Cada escena tiene dos opciones con costos independientes de Vida, Oro y Honor.
 */
public class StoryScene {
    private final int id;
    private final String backgroundAsset;
    private final String characterAsset;
    private final String narration;
    private final String optionA;
    private final String optionB;
    private final int deltaVidaA;
    private final int deltaOroA;
    private final int deltaHonorA;
    private final int deltaVidaB;
    private final int deltaOroB;
    private final int deltaHonorB;
    private final int nextIdA;
    private final int nextIdB;
    private final boolean isFinalScene;

    public StoryScene(int id, String backgroundAsset, String characterAsset, String narration,
                      String optionA, int deltaVidaA, int deltaOroA, int deltaHonorA, int nextIdA,
                      String optionB, int deltaVidaB, int deltaOroB, int deltaHonorB, int nextIdB,
                      boolean isFinalScene) {
        this.id = id;
        this.backgroundAsset = backgroundAsset;
        this.characterAsset = characterAsset;
        this.narration = narration;
        this.optionA = optionA;
        this.deltaVidaA = deltaVidaA;
        this.deltaOroA = deltaOroA;
        this.deltaHonorA = deltaHonorA;
        this.nextIdA = nextIdA;
        this.optionB = optionB;
        this.deltaVidaB = deltaVidaB;
        this.deltaOroB = deltaOroB;
        this.deltaHonorB = deltaHonorB;
        this.nextIdB = nextIdB;
        this.isFinalScene = isFinalScene;
    }

    public int getId() { return id; }
    public String getBackgroundAsset() { return backgroundAsset; }
    public String getCharacterAsset() { return characterAsset; }
    public String getNarration() { return narration; }
    public String getOptionA() { return optionA; }
    public String getOptionB() { return optionB; }
    public int getDeltaVidaA() { return deltaVidaA; }
    public int getDeltaOroA() { return deltaOroA; }
    public int getDeltaHonorA() { return deltaHonorA; }
    public int getDeltaVidaB() { return deltaVidaB; }
    public int getDeltaOroB() { return deltaOroB; }
    public int getDeltaHonorB() { return deltaHonorB; }
    public int getNextIdA() { return nextIdA; }
    public int getNextIdB() { return nextIdB; }
    public boolean isFinal() { return isFinalScene; }

    /** Genera texto del botón A con costos visibles */
    public String getOptionAWithCosts() {
        return optionA + "\n" + formatCosts(deltaVidaA, deltaOroA, deltaHonorA);
    }

    /** Genera texto del botón B con costos visibles */
    public String getOptionBWithCosts() {
        return optionB + "\n" + formatCosts(deltaVidaB, deltaOroB, deltaHonorB);
    }

    private String formatCosts(int dv, int dor, int dh) {
        StringBuilder sb = new StringBuilder();
        if (dv != 0) sb.append(dv > 0 ? "+" : "").append(dv).append(" ❤️ ");
        if (dor != 0) sb.append(dor > 0 ? "+" : "").append(dor).append(" 💰 ");
        if (dh != 0) sb.append(dh > 0 ? "+" : "").append(dh).append(" ⭐");
        String result = sb.toString().trim();
        return result.isEmpty() ? "Sin costo" : result;
    }
}
