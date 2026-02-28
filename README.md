Corpas Game - Hamburguesa Attack
Lo he hecho con libGDX y Kotlin.

**¿De qué va?**

Mueves mi cara por la base de la pantalla para comerte las hamburguesas que caen. Cada bocado suma un punto y hace que caigan más rápido.

**Aspectos Técnicos**

 Lo he desarrollado aplicando los estándares vistos en clase (basado en Code & Coke / Resuacode):

Arquitectura limpia: Separado en MenuScreen y GameScreen mediante la clase Game.

Pantalla adaptativa: Uso de OrthographicCamera y FitViewport. Redimensiona la ventana lo que quieras, nada se deforma.

Hitboxes: Las colisiones AABB (overlaps()) usan rectángulos invisibles más pequeños que las imágenes. Tiene que acercarse mucho para hacer la accion de comer.

Texto:  Para el texto he usado el BitmapFont por defecto, escalado a propósito para conseguir ese rollo pixelado de los 90.

memoria: Liberación de GPU y RAM usando dispose() al cerrar las pantallas.
