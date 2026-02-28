package com.corpas.corpasgame

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Screen
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.OrthographicCamera
import com.badlogic.gdx.utils.Align
import com.badlogic.gdx.utils.ScreenUtils
import com.badlogic.gdx.utils.viewport.FitViewport

class GameOverScreen(val game: MainGame, val scoreFinal: Int) : Screen {

    private val camera = OrthographicCamera()
    private val viewport = FitViewport(800f, 480f, camera)

    override fun render(delta: Float) {
        // Pantalla en rojo cuan o se pierde
        ScreenUtils.clear(Color(0.6f, 0.1f, 0.1f, 1f))

        camera.update()
        game.batch.projectionMatrix = camera.combined

        game.batch.begin()
        game.font.color = Color.WHITE


        game.font.draw(game.batch, "¡GAME OVER, CRIATURA DE CORPAS!", 0f, 300f, 800f, Align.center, false)
        game.font.draw(game.batch, "Puntuacion final: $scoreFinal", 0f, 250f, 800f, Align.center, false)
        game.font.draw(game.batch, "Toca la pantalla para volver a jugar", 0f, 180f, 800f, Align.center, false)

        game.batch.end()

        // Reiniciar el juego al tocar la pantalla
        if (Gdx.input.isTouched) {
            game.screen = GameScreen(game)
            dispose()
        }
    }

    override fun resize(width: Int, height: Int) {
        viewport.update(width, height, true)
    }

    override fun show() {}
    override fun pause() {}
    override fun resume() {}
    override fun hide() {}
    override fun dispose() {}
}
