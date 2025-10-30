package droids;

public class HealerDroid extends Droid {
    public HealerDroid(String name) { super(name, 80, 10); }

    @Override
    public void attack(Droid target) {
        health += 15;
        if (health > 100) health = 100;
    }
}

