package droids;

public abstract class Droid {
    protected String name;
    protected int health;
    protected int damage;

    public Droid(String name, int health, int damage) {
        this.name = name;
        this.health = health;
        this.damage = damage;
    }

    public boolean isAlive() { return health > 0; }

    public void takeDamage(int amount) {
        health -= amount;
        if (health < 0) health = 0;
    }

    public int getHealth() {
        return health;
    }

    public String getName() {
        return name;
    }

    public abstract void attack(Droid target);

    @Override
    public String toString() {
        return name + " [HP=" + health + ", DMG=" + damage + "]";
    }
}



