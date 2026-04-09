package com.example.buildidea

import org.bukkit.plugin.java.JavaPlugin

class Main : JavaPlugin() {
    override fun onEnable() {

        getCommand("buildidea")?.setExecutor(BuildIdeaCommand())

        logger.info("BuildIdea プラグインが有効になりました！")
    }
}
