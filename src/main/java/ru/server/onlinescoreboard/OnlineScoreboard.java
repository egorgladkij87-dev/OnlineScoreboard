
package ru.server.onlinescoreboard;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Score;

import java.util.HashSet;
import java.util.Set;

public class OnlineScoreboard extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("OnlineScoreboard запущен!");

        Bukkit.getScheduler().runTaskTimer(
                this,
                this::updateOnline,
                1L,
                20L
        );
    }

    private void updateOnline() {
        int online = Bukkit.getOnlinePlayers().size();

        Set<Scoreboard> scoreboards = new HashSet<>();

        scoreboards.add(
                Bukkit.getScoreboardManager().getMainScoreboard()
        );

        for (Player player : Bukkit.getOnlinePlayers()) {
            scoreboards.add(player.getScoreboard());
        }

        Component displayName = Component.empty()
                .append(Component.text("Онлайн: ", NamedTextColor.WHITE))
                .append(Component.text(
                        String.valueOf(online),
                        NamedTextColor.GREEN
                ));

        int updated = 0;

        for (Scoreboard scoreboard : scoreboards) {
            Objective objective = scoreboard.getObjective("board");

            if (objective == null) {
                continue;
            }

            Score score = objective.getScore("line02");
            score.customName(displayName);
            updated++;
        }

        if (updated == 0) {
            getLogger().warning(
                    "Не найдена строка line02 в scoreboard board!"
            );
        }
    }
}
