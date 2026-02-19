# 🐉 La Leyenda de Aldric

**Módulo:** Programación Multimedia y Dispositivos Móviles  
**Unidad:** Tema 12 – Los Juegos en Android  
**Opción elegida:** A — Storytelling Interactivo (Animación Nativa de UI)  
**Autor:** Alex Whut  
**Tecnología:** Android Nativo (Java) | API 24+  

---

## 📖 Descripción del Proyecto

*La Leyenda de Aldric* es una aplicación Android de tipo cuento interactivo en la que el jugador toma decisiones que afectan directamente el desarrollo y el desenlace de la historia. El protagonista, Aldric, un joven herrero, debe rescatar a la princesa Seraphina del dragón Malachar, atravesando 20 escenas con dilemas morales, combates y alianzas.

La aplicación no actúa como una presentación estática: cada pantalla tiene vida propia gracias al uso intensivo de la API de animación de Android, efectos de partículas personalizadas, transiciones de escena fluidas y gráficos vectoriales animados.

---

## 🎮 Características del Juego

| Característica | Detalle |
|---|---|
| Escenas narrativas | 20 escenas con decisiones binarias |
| Sistema de recursos | ❤️ Vida / 💰 Oro / ⭐ Honor (iniciales: 100 / 50 / 0) |
| Finales posibles | 4 finales + Game Over (según honor acumulado y recursos) |
| Mecánica de riesgo | Opciones heroicas → cuestan Vida, dan Honor. Opciones seguras → cuestan Oro, no dan Honor |
| Persistencia | Mejor Honor guardado entre partidas con SharedPreferences |
| Música | Bucle de música de fondo con MediaPlayer, control de volumen y mute |
| Partículas | Vista personalizada con Canvas: 28 partículas mágicas flotantes por escena |
| Pantalla completa | Barras del sistema ocultas en todas las actividades |
| Splash screen | Pantalla de carga con logo sobre fondo ilustrado |

---

## 🛠️ Requisitos Técnicos Cumplidos (Opción A)

### ✅ 1. Interpolación de Movimiento — ObjectAnimator con curvas no lineales

En `StoryFragment.java`, al cargar cada escena el personaje entra con una animación de deslizamiento y fundido simultáneos. La curva no lineal proviene del `AccelerateDecelerateInterpolator` por defecto de `ObjectAnimator`. En el `AnimatedVectorDrawable` se usa explícitamente `@android:interpolator/fast_out_slow_in`.

```java
// StoryFragment.java — animación de entrada del personaje
ObjectAnimator fadeIn  = ObjectAnimator.ofFloat(character, View.ALPHA, 0f, 1f);
ObjectAnimator slideIn = ObjectAnimator.ofFloat(character, View.TRANSLATION_X, -200f, 0f);
fadeIn.setDuration(500);
slideIn.setDuration(500);
fadeIn.start();
slideIn.start();
```

En los fragmentos de final se añade animación de escala de tipo "zoom in" suavizado:

```java
// FinalHappyFragment.java — entrada con zoom y fundido
ObjectAnimator.ofFloat(imgFinal, View.ALPHA,   0f,   1f).setDuration(1000).start();
ObjectAnimator.ofFloat(imgFinal, View.SCALE_X, 0.8f, 1f).setDuration(1000).start();
ObjectAnimator.ofFloat(imgFinal, View.SCALE_Y, 0.8f, 1f).setDuration(1000).start();
```

---

### ✅ 2. Transiciones de Escena — TransitionManager con Fade

Cada cambio de escena, pantalla de game over o final utiliza `TransitionManager.beginDelayedTransition()` con un objeto `Fade`, garantizando continuidad visual sin saltos bruscos.

```java
// MainActivity.java — transición entre fragmentos
Transition transition = new Fade();
transition.setDuration(280); // 400ms game over, 500ms finales
TransitionManager.beginDelayedTransition(rootContainer, transition);
getSupportFragmentManager()
    .beginTransaction()
    .replace(R.id.scene_container, fragment)
    .commitNow();
```

---

### ✅ 3. Gráficos Vectoriales Animados — AnimatedVectorDrawable

Se incluye `avd_dragon_eye.xml`, un `AnimatedVectorDrawable` que anima el parpadeo del ojo del dragón escalando el eje Y del grupo `eye` de 1.0 a 0.2 de forma infinita con reversión, produciendo el efecto de un ojo que abre y cierra.

**`res/drawable/avd_dragon_eye.xml`**
```xml
<animated-vector android:drawable="@drawable/dragon_eye_vector">
    <target
        android:name="eye"
        android:animation="@animator/eye_blink" />
</animated-vector>
```

**`res/animator/eye_blink.xml`**
```xml
<objectAnimator
    android:propertyName="scaleY"
    android:valueFrom="1"
    android:valueTo="0.2"
    android:interpolator="@android:interpolator/fast_out_slow_in"
    android:repeatCount="infinite"
    android:repeatMode="reverse"
    android:duration="600" />
```

El vector `dragon_eye_vector.xml` define dos `<path>`: esclerótica blanca y pupila oscura, agrupados con nombre `eye` como objetivo de la animación.

---

### ✅ 4. Coreografía — Múltiples animaciones coordinadas en paralelo

En los fragmentos de final, tres `ObjectAnimator` independientes se lanzan simultáneamente desde `view.post()` coordinando fade + escala X + escala Y. El sistema de partículas `ParticleView` mantiene además animación continua independiente en 28 partículas a ~25 FPS.

```java
// Coreografía de entrada: alpha + scaleX + scaleY en paralelo
imgFinal.setAlpha(0f);
imgFinal.setScaleX(0.8f);
imgFinal.setScaleY(0.8f);
view.post(() -> {
    ObjectAnimator.ofFloat(imgFinal, View.ALPHA,   0f,   1f).setDuration(1000).start();
    ObjectAnimator.ofFloat(imgFinal, View.SCALE_X, 0.8f, 1f).setDuration(1000).start();
    ObjectAnimator.ofFloat(imgFinal, View.SCALE_Y, 0.8f, 1f).setDuration(1000).start();
});
```

---

## ✨ Extras Implementados

### ParticleView — Vista Canvas personalizada

`ParticleView.java` es una subclase de `View` que dibuja partículas flotantes con `Canvas.drawCircle()` y efecto de brillo (`setShadowLayer`). Cada partícula tiene ciclo de vida propio con fade in/out. 12 paletas de color según la escena activa. Animación a ~25 FPS con `Handler.postDelayed()`.

```java
// Oscilación lateral suave con función sinusoidal
p.x += (float) Math.sin(p.y * 0.03 + p.phase) * 0.6f;
```

### MusicManager — Singleton de música de fondo

Gestiona un `MediaPlayer` en bucle infinito. Persiste entre actividades. Controles:
- **Tap** en botón volumen → mute/unmute
- **Long press** → `SeekBar` en diálogo
- Volumen y estado mute guardados en `SharedPreferences`

### Sistema de Recursos con Balance

| Recursos | Valor inicial | Game Over si... |
|---|---|---|
| ❤️ Vida | 100 | llega a 0 |
| 💰 Oro | 50 | llega a 0 |
| ⭐ Honor | 0 | determina el final |

Opciones heroicas cuestan Vida (+Honor). Opciones seguras cuestan Oro (sin Honor). El jugador debe balancear ambos recursos a lo largo de 20 escenas.

### Pantalla Completa

Todas las actividades ocultan barras del sistema usando `WindowInsetsControllerCompat`:

```java
WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
WindowInsetsControllerCompat controller =
    new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
controller.setSystemBarsBehavior(BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
controller.hide(WindowInsetsCompat.Type.systemBars());
```

---

## 📐 Estructura del Proyecto

```
com.onfu.fantasytale/
├── SplashActivity.java         Pantalla de carga
├── MenuActivity.java           Menú principal (episodios, créditos, volumen)
├── MainActivity.java           Controlador del juego + HUD de recursos
├── GameState.java              Estado estático del jugador
├── StoryScene.java             Modelo de datos de una escena
├── StoryRepository.java        Base de datos de las 20 escenas
├── StoryFragment.java          Fragment genérico para todas las escenas
├── GameOverFragment.java       Pantalla de muerte
├── FinalHappyFragment.java     Final Feliz  (honor ≥ 22)
├── FinalGoodFragment.java      Final Bueno  (honor ≥ 14)
├── FinalNeutralFragment.java   Final Neutro (honor ≥ 7)
├── FinalDarkFragment.java      Final Oscuro (honor < 7)
├── ParticleView.java           Vista Canvas de partículas mágicas
└── MusicManager.java           Singleton de música

res/
├── layout/                     Layouts de actividades y fragmentos
├── drawable/
│   ├── avd_dragon_eye.xml      AnimatedVectorDrawable (parpadeo del dragón)
│   ├── dragon_eye_vector.xml   VectorDrawable base del ojo
│   ├── btn_medieval_selector.xml  Botón con StateListDrawable
│   ├── hud_background.xml      Fondo de madera del HUD
│   └── splash_screen.xml       Layer-list: bg.png + logo.png centrado
├── animator/
│   └── eye_blink.xml           ObjectAnimator del parpadeo vectorial
├── raw/
│   └── bg_music.mp3            Música de fondo en bucle
└── values/
    ├── themes.xml              Temas (pantalla completa, colores)
    └── styles.xml              Estilos de botones medievales
```

---

## 🎯 Tabla de Finales

| Honor acumulado | Final | Descripción |
|---|---|---|
| ≥ 22 | 🌟 Final Feliz | Aldric y Seraphina juntos bajo el atardecer dorado |
| ≥ 14 | 😊 Final Bueno | El reino es libre, Aldric es recordado como héroe |
| ≥ 7  | 😐 Final Neutro | La paz llega, pero Aldric regresa solo a la herrería |
| < 7  | 🌑 Final Oscuro | Aldric es olvidado. Una estatua rota lo recuerda |
| vida=0 | 💀 Game Over | Caído en batalla |
| oro=0  | 💀 Game Over | Sin recursos, abandonado |

---

## 📦 APK Descargable

El archivo APK compilado está disponible en la sección **[Releases](../../releases)** del repositorio.

---

## 📱 Instalación

### Requisitos

| Requisito | Versión |
|---|---|
| Android Studio | Ladybug 2024.2.1 o superior |
| JDK | 11 o superior |
| SDK mínimo | API 24 (Android 7.0 Nougat) |
| SDK objetivo | API 36 |
| Gradle | 8.x (Kotlin DSL) |

### Pasos

**1. Clonar el repositorio**
```bash
git clone https://github.com/whutc/fantasytale.git
cd fantasytale
```

**2. Abrir en Android Studio**
```
File → Open → seleccionar la carpeta /fantasytale (subcarpeta interna del repo)
```
Esperar a que Gradle sincronice automáticamente.

**3. Compilar y ejecutar**
- Conectar dispositivo Android con depuración USB activada, o iniciar emulador API 24+
- Pulsar **Run** ▶️ o usar `Shift + F10`

**4. Generar APK**
```
Build → Generate Signed App Bundle / APK → APK → seguir el asistente
```

---

## 📋 Dependencias

```toml
appcompat        = "1.7.1"
material         = "1.13.0"
activity         = "1.12.4"
constraintlayout = "2.2.1"
cardview         = "1.0.0"
```

No se utilizan motores externos ni librerías de animación de terceros.

---

## 👤 Autor

| Campo | Dato |
|---|---|
| Nombre | Alex Whut |
| Módulo | Programación Multimedia y Dispositivos Móviles |
| Práctica | Tema 12 — Desarrollo de Videojuegos y Animación en Android |
| Año | 2026 |
