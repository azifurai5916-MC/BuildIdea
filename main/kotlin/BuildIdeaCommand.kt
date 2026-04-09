package com.example.buildidea

import org.bukkit.ChatColor
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

class BuildIdeaCommand : CommandExecutor {
    private val generator = IdeaGenerator()

    override fun onCommand(sender: CommandSender, command: Command, label: String, args: Array<out String>): Boolean {

        if (sender !is Player) {
            sender.sendMessage("${ChatColor.RED}このコマンドはプレイヤーのみ実行可能です。")
            return true
        }

        val (genre, type) = generator.generate()

        sender.sendMessage("${ChatColor.AQUA}========== [建築アイデア] ==========")
        sender.sendMessage("${ChatColor.YELLOW}ジャンル: ${ChatColor.WHITE}$genre")
        sender.sendMessage("${ChatColor.YELLOW}種類:     ${ChatColor.WHITE}$type")
        sender.sendMessage("${ChatColor.AQUA}====================================")

        return true
    }
}
