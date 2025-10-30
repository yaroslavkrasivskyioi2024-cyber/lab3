package game;

import droids.*;
import java.util.*;

public class TeamBattle {
    private final List<Droid> team1;
    private final List<Droid> team2;

    public TeamBattle(List<Droid> team1, List<Droid> team2) {
        this.team1 = team1;
        this.team2 = team2;
    }

    public String start() {
        StringBuilder log = new StringBuilder();
        Random rand = new Random();
        log.append("\n--- Командна битва ---\n");

        while(teamAlive(team1) && teamAlive(team2)) {
            Droid a = getAlive(team1, rand);
            Droid b = getAlive(team2, rand);

            a.attack(b);
            log.append(a.getName()).append(" атакує ").append(b.getName())
                    .append(", HP ").append(b.getHealth()).append("\n");

            if(b.isAlive()) {
                b.attack(a);
                log.append(b.getName()).append(" атакує ").append(a.getName())
                        .append(", HP ").append(a.getHealth()).append("\n");
            }
        }

        if(teamAlive(team1)) log.append("Перемогла команда 1!\n");
        else log.append("Перемогла команда 2!\n");

        System.out.println(log);
        return log.toString();
    }

    private boolean teamAlive(List<Droid> team) {
        return team.stream().anyMatch(Droid::isAlive);
    }

    private Droid getAlive(List<Droid> team, Random rand) {
        Droid d;
        do { d = team.get(rand.nextInt(team.size())); } while(!d.isAlive());
        return d;
    }
}

