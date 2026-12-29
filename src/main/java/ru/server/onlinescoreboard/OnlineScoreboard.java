
package ru.server.onlinescoreboard;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;

public class OnlineScoreboard extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("OnlineScoreboard запущен!");

        // Обновление каждую секунду
        Bukkit.getScheduler().runTaskTimer(this, this::updateOnline, 0L, 20L);
    }

    private void updateOnline() {
        Scoreboard scoreboard = Bukkit.getScoreboardManager()
                .getMainScoreboard();

        Objective objective = scoreboard.getObjective("board");

        if (objective == null) {
            return;
        }

        int online = Bukkit.getOnlinePlayers().size();

        Score score = objective.getScore("line02");

        Component displayName = Component.empty()
                .append(Component.text("Онлайн: ", NamedTextColor.WHITE))
                .append(Component.text(
                        String.valueOf(online),
                        NamedTextColor.GREEN
                ));

        score.customName(displayName);
    }
}
