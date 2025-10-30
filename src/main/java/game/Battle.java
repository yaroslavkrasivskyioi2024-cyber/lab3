package game;

import droids.*;

public class Battle {
    private final Droid d1;
    private final Droid d2;

    public Battle(Droid d1, Droid d2) {
        this.d1 = d1;
        this.d2 = d2;
    }

    public String start() {
        StringBuilder log = new StringBuilder();
        log.append("\nБитва: ").append(d1).append(" vs ").append(d2).append("\n");

        while(d1.isAlive() && d2.isAlive()) {
            d1.attack(d2);
            log.append(d1.getName()).append(" атакує ").append(d2.getName())
                    .append(", HP ").append(d2.getHealth()).append("\n");
            if (!d2.isAlive()) break;

            d2.attack(d1);
            log.append(d2.getName()).append(" атакує ").append(d1.getName())
                    .append(", HP ").append(d1.getHealth()).append("\n");
        }

        if(d1.isAlive()) log.append("Переміг ").append(d1.getName()).append("\n");
        else log.append("Переміг ").append(d2.getName()).append("\n");

        System.out.println(log);
        return log.toString();
    }
}

