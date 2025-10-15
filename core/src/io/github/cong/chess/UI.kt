package io.github.cong.chess

import arc.ApplicationListener
import arc.util.Log

class UI : ApplicationListener {
    override fun init() {
        Log.info("UI initial")
        super.init()
    }

    override fun resize(width: Int, height: Int) {
        super.resize(width, height)
    }

    override fun update() {
        super.update()
    }

}