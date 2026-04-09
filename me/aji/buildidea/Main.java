package me.aji.buildidea;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Random;

public class Main extends JavaPlugin {

    private final Random random = new Random();

    private final String[] genres = {
            "ファンタジー", "スチームパンク", "和風", "洋風", "現代風", "未来風", "中華風",
            "造形（人）", "造形（物）", "造形（生き物）"
    };

    private final String[] normalTypes = {
            "家", "城", "倉庫", "教会", "店"
    };

    private final String[] humanTypes = {
            "鯖民", "芸能人", "オリジナル"
    };

    private final String[] objectTypes = {
            "乗り物", "家具", "インフラ整備"
    };

    private final String[] animalTypes = {
            "犬", "猫", "鳥", "ライオン", "ゾウ", "キリン", "ゴリラ", "猿", "ペガサス", "グリフォン"
    };

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (command.getName().equalsIgnoreCase("buildidea")) {

            if (!(sender instanceof Player)) {
                sender.sendMessage("プレイヤーのみ実行可能");
                return true;
            }

            Player player = (Player) sender;

            int genreIndex = random.nextInt(genres.length);
            String genre = genres[genreIndex];

            String type = "";

            if (genreIndex <= 6) {
                type = normalTypes[random.nextInt(normalTypes.length)];
            } else if (genreIndex == 7) {
                type = humanTypes[random.nextInt(humanTypes.length)];
            } else if (genreIndex == 8) {
                type = objectTypes[random.nextInt(objectTypes.length)];
            } else if (genreIndex == 9) {
                type = animalTypes[random.nextInt(animalTypes.length)];
            }

            player.sendMessage("§6§l[BuildIdea] §r§aジャンル: §e" + genre + " §7| §a種類: §e" + type);

            return true;
        }

        return false;
    }
}
