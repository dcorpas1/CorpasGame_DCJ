package com.corpas.corpasgame

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Screen
import com.badlogic.gdx.audio.Music
import com.badlogic.gdx.audio.Sound
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.OrthographicCamera
import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.math.MathUtils
import com.badlogic.gdx.math.Rectangle
import com.badlogic.gdx.math.Vector3
import com.badlogic.gdx.utils.Array
import com.badlogic.gdx.utils.ScreenUtils
import com.badlogic.gdx.utils.TimeUtils
import com.badlogic.gdx.utils.viewport.FitViewport

class GameScreen(val game: MainGame) : Screen {

    private lateinit var fondoImage: Texture
    private lateinit var caraImage: Texture
    private lateinit var hamburguesaImage: Texture
    private lateinit var comerSound: Sound
    private lateinit var musicaFondo: Music

    private lateinit var camera: OrthographicCamera
    private lateinit var viewport: FitViewport

    private lateinit var caraRect: Rectangle
    private val hamburguesasArr = Array<Rectangle>()
    private var lastDropTime: Long = 0
    private var score = 0
    private var vidas = 3 // las 3 vidas para el Game Over
    private var velocidadCaida = 200f

    override fun show() {
        fondoImage = Texture(Gdx.files.internal("fondo.png"))
        caraImage = Texture(Gdx.files.internal("cara.png"))
        hamburguesaImage = Texture(Gdx.files.internal("hamburguesa.png"))
        comerSound = Gdx.audio.newSound(Gdx.files.internal("comer.mp3"))
        musicaFondo = Gdx.audio.newMusic(Gdx.files.internal("musica.mp3"))

        musicaFondo.isLooping = true
        musicaFondo.play()

        camera = OrthographicCamera()
        viewport = FitViewport(800f, 480f, camera)

        // caja deb colision (HITBOX)  para mi cara
        // Esto actuará como la boca en el centro de la imagen
        caraRect = Rectangle()
        caraRect.width = 40f
        caraRect.height = 40f
        caraRect.x = 800f / 2 - caraRect.width / 2
        caraRect.y = 20f

        spawnHamburguesa()
    }

    private fun spawnHamburguesa() {
        val hamburguesa = Rectangle()
        // caja de colision para la hamburguesa
        hamburguesa.width = 30f
        hamburguesa.height = 30f
        // he ajustado los bordes para que la imagen no se salga de la pantalla
        hamburguesa.x = MathUtils.random(30f, 800f - 90f)
        hamburguesa.y = 480f
        hamburguesasArr.add(hamburguesa)
        lastDropTime = TimeUtils.nanoTime()
    }

    override fun render(delta: Float) {
        ScreenUtils.clear(Color.BLACK)
        camera.update()
        game.batch.projectionMatrix = camera.combined

        game.batch.begin()
        game.batch.draw(fondoImage, 0f, 0f, 800f, 480f)
        game.font.color = Color.YELLOW
        game.font.draw(game.batch, "Score: $score", 20f, 460f)

        // Marcador de vidas
        game.font.color = Color.RED
        game.font.draw(game.batch, "Vidas: $vidas", 700f, 460f)

        // La imagen de la cara
        game.batch.draw(caraImage, caraRect.x - 30f, caraRect.y - 40f, 100f, 120f)

        for (h in hamburguesasArr) {
            // La imagen de la hamburguesa
            game.batch.draw(hamburguesaImage, h.x - 30f, h.y - 25f, 90f, 80f)
        }
        game.batch.end()

        if (Gdx.input.isTouched) {
            val touchPos = Vector3(Gdx.input.x.toFloat(), Gdx.input.y.toFloat(), 0f)
            viewport.unproject(touchPos)
            caraRect.x = touchPos.x - caraRect.width / 2
        }

        // Evito que se salga de la pantalla
        caraRect.x = MathUtils.clamp(caraRect.x, 30f, 800f - 70f)

        if (TimeUtils.nanoTime() - lastDropTime > 1000000000) spawnHamburguesa()

        val iter = hamburguesasArr.iterator()
        while (iter.hasNext()) {
            val h = iter.next()
            h.y -= velocidadCaida * delta

            // Desaparece cuando la hamburguesa toca el suelo
            if (h.y + 50f < 0) {
                vidas-- // se resta una vida
                iter.remove()
            }

            // colision, tienen que estar superpuestas para chocar
            if (h.overlaps(caraRect)) {
                score++
                comerSound.play()
                velocidadCaida += 10f
                iter.remove()
            }
        }

        // Si te quedas sin vidas, vas a la pantalla de Game Over
        if (vidas <= 0) {
            game.screen = GameOverScreen(game, score)
            dispose()
        }
    }

    override fun resize(width: Int, height: Int) {
        viewport.update(width, height, true)
    }

    override fun dispose() {
        fondoImage.dispose()
        caraImage.dispose()
        hamburguesaImage.dispose()
        comerSound.dispose()
        musicaFondo.dispose()
    }

    override fun pause() {}
    override fun resume() {}
    override fun hide() {}
}
