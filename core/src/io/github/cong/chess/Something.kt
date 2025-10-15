package io.github.cong.chess

import arc.ApplicationCore

class Something : ApplicationCore() {
    var world: World? = null
    var ui: UI? = null
    override fun setup() {
        add(World().also { world = it })
        add(UI().also { ui = it })
    }
}