package com.corpas.corpasgame

import com.badlogic.gdx.Game
import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.SpriteBatch

class MainGame : Game() {
    lateinit var batch: SpriteBatch
    lateinit var font: BitmapFont

    override fun create() {
        batch = SpriteBatch()
        font = BitmapFont()
        // Arranco en la pantalla de menú
        this.setScreen(MenuScreen(this))
    }

    override fun dispose() {
        batch.dispose() // Limpiamos la memoria obligatoria
        font.dispose()
        super.dispose()
    }
}
