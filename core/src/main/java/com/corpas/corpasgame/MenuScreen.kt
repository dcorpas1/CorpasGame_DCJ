package com.corpas.corpasgame

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Screen
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.OrthographicCamera
import com.badlogic.gdx.utils.ScreenUtils
import com.badlogic.gdx.utils.viewport.FitViewport

class MenuScreen(val game: MainGame) : Screen {

    // Añado camara al menú para que siempre esté centrado
    private val camera = OrthographicCamera()
    private val viewport = FitViewport(800f, 480f, camera)

    override fun render(delta: Float) {
        // Fondo naranja
        ScreenUtils.clear(Color(0.8f, 0.5f, 0.2f, 1f))

        camera.update()
        game.batch.projectionMatrix = camera.combined

        game.batch.begin()
        game.font.color = Color.WHITE
        // Coordenadas calculadas para el centro de una pantalla de 800x480
        game.font.draw(game.batch, "¡CORPAS GAME - HAMBURGUESA ATTACK!", 260f, 300f)
        game.font.draw(game.batch, "Toca la pantalla para empezar a comer", 270f, 200f)
        game.batch.end()

        // Pasar a jugar al tocar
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
