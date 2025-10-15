package io.github.cong.chess.ui

import arc.Core
import arc.graphics.Color
import arc.graphics.g2d.Font
import arc.scene.style.TextureRegionDrawable
import arc.scene.ui.Label

object Styles {
    var font = Font(Core.files.internal("sprites/default.fnt"))
    var dim = (Core.atlas.drawable("white") as TextureRegionDrawable).tint(0f, 0f, 0f, 0.45f)
    fun load() {
        Core.scene.addStyle(Label.LabelStyle::class.java, object : Label.LabelStyle() {
            init {
                font = Styles.font
                fontColor = Color.white
            }
        })
    }
}