PRÁCTICA DE LABORATORIO - LENGUAJES DE PROGRAMACIÓN III
SESIÓN N° 08 (PRÁCTICA N° 10): JAVA SWING AVANZADO
Integrantes: Meza Moscoso Fabrizio Andre / Vera Urday Luis Javier
Universidad Católica de Santa María - Escuela Profesional de Ingeniería de Sistemas

==========================================================================
1. CONTENIDO DEL ZIP
==========================================================================
Cada carpeta es un proyecto Java independiente, ya preparado para Eclipse
(incluye los archivos .project, .classpath y .settings).

Actividad_1_Binding            Binding de datos manual (ejemplo de la guía + aplicación similar)
   binding.AppBinding            -> ejemplo de la guía (Persona)
   binding.AppEstudiante         -> aplicación similar (Estudiante)
Actividad_2_Graficos           Gráficos simples y avanzados con Swing
   graficos.AppGraficos          -> ejemplo Graphics (guía)
   graficos.AppGraficos2D        -> ejemplo Graphics2D con transformaciones (guía)
   graficos.AppGraficoBarras     -> ejemplo de visualización de datos (guía)
   graficos.AppFiguras           -> aplicación similar con Graphics (escena)
   graficos.AppGraficoCircular   -> aplicación similar con Graphics2D (gráfico circular)
Actividad_3_Multimedia_Audio   Audio con javax.sound.sampled
   multimedia.AppAudio           -> ejemplo de la guía (usa sample-3s.wav)
   multimedia.AppAudioArchivo    -> aplicación similar (elige un WAV, volumen, progreso)
Actividad_3_Multimedia_Video   Video con JavaFX (necesita configurar JavaFX, ver punto 3)
   multimedia.VideoExample       -> ejemplo de la guía (usa video.mp4)
   multimedia.AppVideoFX         -> aplicación similar (abrir, reproducir, pausar, detener, volumen)
Ejercicio_1_Producto           producto.AppProducto
Ejercicio_2_Temperaturas       temperaturas.AppTemperaturas
Ejercicio_3_Efectos            efectos.AppEfectos        (sonidos en la carpeta "sonidos")
Ejercicio_4_Reproductor        reproductor.AppReproductor (pista en la carpeta "musica")

Los archivos de audio (.wav) y el video de prueba (video.mp4) están en la carpeta
raíz de cada proyecto, porque los programas los buscan con una ruta relativa.

==========================================================================
2. CÓMO IMPORTAR Y EJECUTAR EN ECLIPSE
==========================================================================
1) Descomprima el ZIP en una carpeta (por ejemplo C:\LP3\Practica_Java).
2) En Eclipse: File > Import... > General > Existing Projects into Workspace > Next.
3) En "Select root directory" elija la carpeta Practica_Java (la que contiene
   todas las carpetas de actividades y ejercicios). Marque los proyectos que
   desee (se recomienda marcarlos todos) y NO marque "Copy projects into
   workspace" si quiere trabajar sobre la misma carpeta. Pulse Finish.
4) Para ejecutar un programa: abra la clase indicada arriba (la que tiene
   el método main), clic derecho > Run As > Java Application.
5) Los proyectos están configurados con codificación UTF-8 para que se vean
   bien las tildes y la ñ. Si importa solo los archivos .java en otro proyecto,
   configure Project > Properties > Resource > Text file encoding = UTF-8.
6) Los programas de audio deben ejecutarse desde Eclipse (o desde la carpeta
   raíz del proyecto), porque usan rutas relativas como "sonidos/aplausos.wav".
   Se necesita una tarjeta de sonido o dispositivo de audio disponible.

==========================================================================
3. CONFIGURAR JAVAFX (solo para Actividad_3_Multimedia_Video)
==========================================================================
Swing no reproduce video por sí solo, por eso esa parte usa JavaFX.
1) Descargue el JavaFX SDK desde https://openjfx.io (versión compatible con su JDK)
   y descomprímalo, por ejemplo en C:\javafx-sdk-21.
2) En Eclipse: Window > Preferences > Java > Build Path > User Libraries > New...
   Cree la biblioteca "JavaFX" y use "Add External JARs..." para agregar todos
   los .jar de la carpeta lib del SDK.
3) Clic derecho en el proyecto Actividad_3_Multimedia_Video > Build Path >
   Add Libraries... > User Library > JavaFX.
4) Run > Run Configurations > (la clase a ejecutar) > pestaña Arguments >
   VM arguments:
   --module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.swing,javafx.media
5) Ejecute multimedia.VideoExample o multimedia.AppVideoFX.
   Se incluye video.mp4 (H.264 + AAC) como video de prueba.

==========================================================================
4. ESTADO DE VERIFICACIÓN (sea transparente en su informe)
==========================================================================
- Los 7 proyectos de Swing (Actividad 1, Actividad 2, Actividad 3 audio y
  Ejercicios 1 a 4) fueron compilados con javac (JDK 21) sin errores.
- Las ventanas de Actividad 1, Actividad 2, Actividad 3 (audio), Ejercicio 1,
  Ejercicio 2, Ejercicio 3 y Ejercicio 4 se abrieron en un entorno de pruebas
  y se tomaron capturas de su interfaz.
- La REPRODUCCIÓN DE SONIDO no pudo comprobarse en el entorno de pruebas
  (no tenía dispositivo de audio): los botones de audio del Ejercicio 3 y
  del Ejercicio 4 deben probarse en su computadora.
- El proyecto de VIDEO (JavaFX) NO fue compilado ni ejecutado, porque el
  entorno de pruebas no tenía JavaFX. Revise el código y pruébelo en Eclipse
  siguiendo el punto 3.
