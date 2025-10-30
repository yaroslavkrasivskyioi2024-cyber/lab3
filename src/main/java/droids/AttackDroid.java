package droids;

import java.util.Random;

public class AttackDroid extends Droid {
    private final Random rand = new Random();

    public AttackDroid(String name) { super(name, 100, 25); }

    @Override
    public void attack(Droid target) {
        if (rand.nextInt(100) < 25) { // критичний удар 25%
            target.takeDamage(damage * 2);
        } else {
            target.takeDamage(damage);
        }
    }
}


