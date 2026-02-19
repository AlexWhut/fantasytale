package com.onfu.fantasytale;

import java.util.HashMap;
import java.util.Map;

/**
 * Base de datos de las 20 escenas con costos de Vida, Oro y Honor.
 * Constructor: (id, bg, char, narration, optA, dVidaA, dOroA, dHonorA, nextA,
 *                                         optB, dVidaB, dOroB, dHonorB, nextB, isFinal)
 */
public class StoryRepository {
    private static final Map<Integer, StoryScene> scenes = new HashMap<>();

    static {
        // ═══════════════════════════════════════════════
        // ESCENA 1 — El Llamado
        // ═══════════════════════════════════════════════
        scenes.put(1, new StoryScene(1, "bg_village", "hero_aldric",
                "Aldric está en su herrería cuando un mensajero real llega exhausto y cae al suelo.\n\n\"La princesa Seraphina... capturada... el dragón Malachar... nadie se atreve...\"",
                "Partir de inmediato", -10, 0, 1, 2,
                "Pedir un día más para prepararse", 0, -5, 0, 2,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 2 — El Anciano del Camino
        // ═══════════════════════════════════════════════
        scenes.put(2, new StoryScene(2, "bg_road", "old_man",
                "A las afueras del pueblo, un anciano mendigo tirita de frío junto al camino. Sus ojos te miran con esperanza.",
                "Darle la capa", 0, -12, 2, 3,
                "Darle comida", 0, -5, 1, 3,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 3 — El Río Desbordado
        // ═══════════════════════════════════════════════
        scenes.put(3, new StoryScene(3, "bg_river", "little_girl",
                "Un río furioso ha arrastrado a una niña pequeña. Sus padres gritan desesperados desde la orilla. La corriente es brutal.",
                "Lanzarse al río", -15, 0, 2, 4,
                "Lanzar una cuerda", 0, -8, 0, 4,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 4 — Los Lobos y los Niños
        // ═══════════════════════════════════════════════
        scenes.put(4, new StoryScene(4, "bg_forest", "children_wolves",
                "Tres niños pastores están acorralados por una manada de lobos hambrientos en el bosque. Los lobos gruñen con ferocidad.",
                "Luchar contra los lobos", -15, 0, 2, 5,
                "Crear distracción con antorcha", 0, -8, 0, 5,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 5 — La Taberna de la Encrucijada
        // ═══════════════════════════════════════════════
        scenes.put(5, new StoryScene(5, "bg_tavern", "hero_aldric",
                "Un tabernero misterioso te ofrece información crucial sobre un atajo al castillo de Malachar. Pero su precio es alto.",
                "Pagar la información", 0, -12, 0, 6,
                "Buscar el camino solo", -12, 0, 0, 6,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 6 — Sir Brennan, el Caballero Caído
        // ═══════════════════════════════════════════════
        scenes.put(6, new StoryScene(6, "bg_road", "knight_brennan",
                "En el camino encuentras a Sir Brennan, un caballero real herido con una flecha en el hombro. Está débil pero lúcido.",
                "Curar y compartir provisiones", -5, -8, 2, 7,
                "Solo curar la herida", -3, 0, 1, 7,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 7 — El Puente del Troll
        // ═══════════════════════════════════════════════
        scenes.put(7, new StoryScene(7, "bg_bridge", "troll_bridge",
                "Un troll enorme bloquea el único puente sobre el abismo. Exige un tributo en oro o un duelo de ingenio.",
                "Duelo de ingenio", -10, 0, 1, 8,
                "Pagar tributo", 0, -12, 0, 8,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 8 — La Aldea Quemada
        // ═══════════════════════════════════════════════
        scenes.put(8, new StoryScene(8, "bg_burning_village", "hero_aldric",
                "Una aldea arde en llamas. Los habitantes huyen despavoridos. El fuego se acerca a una casa donde hay gente atrapada gritando.",
                "Entrar al edificio en llamas", -20, 0, 3, 9,
                "Organizar evacuación", -5, -5, 0, 9,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 9 — La Bruja del Bosque Negro
        // ═══════════════════════════════════════════════
        scenes.put(9, new StoryScene(9, "bg_dark_forest", "witch_forest",
                "Una bruja emerge de las sombras. \"Puedo triplicar tu fuerza... a cambio de un recuerdo feliz. ¿Trato hecho?\"",
                "Rechazar el trato", 0, 0, 2, 10,
                "Aceptar el trato", 20, 0, -3, 10,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 10 — El Prisionero de Malachar
        // ═══════════════════════════════════════════════
        scenes.put(10, new StoryScene(10, "bg_dungeon", "prisoner",
                "En las mazmorras del castillo encuentras a un prisionero encadenado. Está débil pero te suplica que lo liberes. Los guardias pueden oírte.",
                "Liberarlo", -10, 0, 2, 11,
                "Dejarle comida y seguir", 0, -8, 0, 11,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 11 — La Guardia Dormida
        // ═══════════════════════════════════════════════
        scenes.put(11, new StoryScene(11, "bg_dungeon", "hero_aldric",
                "Dos guardias del dragón duermen profundamente en el pasillo. Puedes pasar sigilosamente o atarlos para asegurarte.",
                "Pasar sigiloso", 8, 0, 1, 12,
                "Atarlos y revisar sus bolsas", 0, 10, 0, 12,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 12 — El Espejo de la Verdad
        // ═══════════════════════════════════════════════
        scenes.put(12, new StoryScene(12, "bg_dungeon", "magic_mirror",
                "Un espejo mágico en el castillo te muestra tu mayor miedo: fracasar, y que nadie te recuerde. Tu reflejo habla: \"¿Por qué haces esto?\"",
                "Afrontar el miedo", -8, 0, 2, 13,
                "Apartar la mirada", 0, 0, -1, 13,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 13 — La Trampa del Dragón
        // ═══════════════════════════════════════════════
        scenes.put(13, new StoryScene(13, "bg_dragon_lair", "villagers_chained",
                "Malachar ha encadenado a 10 aldeanos como escudo humano en su guarida. Si atacas directamente, los lastimarás.",
                "Negociar y liberar aldeanos", -8, -5, 2, 14,
                "Crear distracción", -15, 0, 0, 14,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 14 — El Dragón Habla
        // ═══════════════════════════════════════════════
        scenes.put(14, new StoryScene(14, "bg_dragon_lair", "dragon_malachar",
                "Malachar, herido, te revela la verdad: él también fue víctima de una maldición lanzada por el rey corrupto. \"No soy tu enemigo... él lo es.\"",
                "Escuchar y romper la maldición", 0, -5, 2, 15,
                "Derrotar al dragón directamente", -15, 0, 0, 15,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 15 — La Princesa Seraphina
        // ═══════════════════════════════════════════════
        scenes.put(15, new StoryScene(15, "bg_dragon_lair", "princess_seraphina",
                "Encuentras a Seraphina. Está ilesa, pero su mirada es sombría. \"Mi padre ordenó mi secuestro para provocar una guerra y mantener el poder.\"",
                "Revelar la verdad al pueblo", -8, 0, 2, 16,
                "Planear con cautela", 0, -5, 0, 16,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 16 — El Rey Corrupto
        // ═══════════════════════════════════════════════
        scenes.put(16, new StoryScene(16, "bg_throne_room", "corrupt_king",
                "De vuelta en el castillo real, el rey intenta silenciarte. Sus guardias te rodean con espadas desenvainadas.",
                "Enfrentarle públicamente", -15, 0, 3, 17,
                "Reunir pruebas primero", 0, -8, 1, 17,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 17 — El Pueblo de Elmira
        // ═══════════════════════════════════════════════
        scenes.put(17, new StoryScene(17, "bg_village", "knight_brennan",
                "Tu pueblo natal, Elmira, ha sido atacado mientras estabas fuera. Los aldeanos necesitan ayuda desesperadamente.",
                "Volver a defender el pueblo", -12, 0, 2, 18,
                "Enviar a Sir Brennan", 0, -5, 0, 18,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 18 — El Último Sacrificio
        // ═══════════════════════════════════════════════
        scenes.put(18, new StoryScene(18, "bg_throne_room", "hero_aldric",
                "Para sellar la maldición del reino, alguien debe renunciar a su mayor deseo. El oráculo te mira fijamente.",
                "Renunciar a la gloria", 5, 3, 2, 19,
                "Sacrificio parcial", -10, 0, 1, 19,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 19 — El Nuevo Líder
        // ═══════════════════════════════════════════════
        scenes.put(19, new StoryScene(19, "bg_village", "knight_brennan",
                "El pueblo debe elegir un nuevo líder justo. La gente te mira expectante. Sir Brennan también está presente.",
                "Proponer a Sir Brennan", 0, 0, 2, 20,
                "Aceptar el liderazgo", 0, 0, -1, 20,
                false));

        // ═══════════════════════════════════════════════
        // ESCENA 20 — El Final (verificación de recursos)
        // ═══════════════════════════════════════════════
        scenes.put(20, new StoryScene(20, "bg_final_sunset", "princess_seraphina",
                "El sol se pone sobre el reino. Seraphina te busca... no como princesa, sino como mujer libre.",
                "", 0, 0, 0, 20,
                "", 0, 0, 0, 20,
                true));
    }

    public static StoryScene getScene(int id) {
        return scenes.get(id);
    }
}
