**_Corpas Game - Hamburguesa Attack DCJ_**

Lo he desarrollado con libGDX y Kotlin.


**1. Introducción**

Nombre del juego: Corpas Game - Hamburguesa Attack.


Temática: Es un arcade donde controlo a mi propio personaje (mi cara) en la parte inferior de la pantalla.


Objetivo: El jugador debe moverse lateralmente para comer las hamburguesas que caen del cielo. 
Cada acierto suma un punto y aumenta la velocidad de caída, pero si una hamburguesa toca el suelo, se pierde una de las 3 vidas disponibles.


2. Desarrollo

**Lógica:**


Movimiento: He aplicado el uso de Delta Time para que el desplazamiento sea fluido e independiente de la potencia del ordenador.


Colisiones: Utilizo un sistema de colisiones basado en rectángulos (AABB) mediante la función overlaps() de libGDX.


Generación: Los elementos aparecen en posiciones X aleatorias en la parte superior para asegurar que cada partida sea distinta.


**Estructura del juego:**


Clases utilizadas: He estructurado el código siguiendo el patrón de diseño de los apuntes (Game + Screen).


Pantallas: El juego cuenta con tres pantallas diferenciadas: MenuScreen (instrucciones), GameScreen (la acción principal) y GameOverScreen (resultado final y reinicio).

3. Conclusiones
Tras el desarrollo, la lección más importante ha sido comprender la diferencia entre la representación gráfica y la lógica. 
Mientras que gráficamente las imágenes ocupan un espacio grande para que se vean bien, la lógica de colisión (el Rectangle) 
debe ser más pequeña y estar centrada. Esto evita que el juego detecte un choque y obliga a que los objetos se toquen visualmente, 
mejorando mucho la experiencia del jugador.
