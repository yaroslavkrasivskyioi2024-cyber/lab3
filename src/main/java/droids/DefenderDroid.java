package droids;

public class DefenderDroid extends Droid {
    public DefenderDroid(String name) { super(name, 150, 15); }

    @Override
    public void attack(Droid target) {
        target.takeDamage(damage);
    }
}
