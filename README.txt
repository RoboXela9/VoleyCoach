VOLEY COACH — PROTOTIPO ANDROID 0.3

Actualizaciones:
- Revisión inicial de postura con capturas lateral y frontal.
- Indicaciones de corrección diferenciadas para colocación y recepción.
- Reglas orientativas con puntos corporales MediaPipe: simetría, elevación de manos, flexión de rodillas y alineación general.
- Correcciones escritas y lectura por voz.
- Referencias técnicas basadas en fundamentos de los manuales FIVB y material educativo olímpico.

Base técnica consultada:
- FIVB Coaches Manual Level II (sección de setting).
- FIVB Top Volley Technical Booklet (setter y recepción).
- Olympic Games: Rachael Adams, hand positioning, fingertip setting, getting underneath the ball.

Compilar:
1. Abre esta carpeta con Android Studio.
2. Espera la sincronización de Gradle.
3. Build > Build APK(s). APK debug en app/build/outputs/apk/debug/.

Limitaciones:
- Prototipo experimental, no validado científicamente como entrenador.
- La revisión de cámara solo estima postura corporal 2D; no reconoce el balón ni verifica el contacto, el giro de muñeca, la presión de dedos, la calidad de la plataforma ni la trayectoria.
- Los ángulos y umbrales son heurísticos y pueden producir falsos avisos. No deben interpretarse como una puntuación deportiva definitiva.
- La captura lateral/frontal depende de que el usuario coloque físicamente el móvil en el ángulo indicado.
- El estilo individual de cada colocador/libero profesional varía; la app usa fundamentos comunes, no copia una técnica individual.
- El contador automático se basa en cambios de postura y puede equivocarse. Usa +1 toque/Deshacer para corregirlo.
- La app requiere conexión para descargar MediaPipe. La voz depende de TTS del WebView/Android.
- Valida las correcciones con tu entrenador y detén el ejercicio si aparece dolor.

Este ZIP contiene el proyecto fuente, no un APK ya compilado.
