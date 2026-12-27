package com.enescebeci

import com.lagradost.cloudstream3.plugins.BasePlugin
import com.lagradost.cloudstream3.plugins.CloudstreamPlugin

@CloudstreamPlugin
class SablonPlugin : BasePlugin() {
    override fun load() {
        registerMainAPI(SablonProvider())
    }
}
