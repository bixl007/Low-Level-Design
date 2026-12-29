// Composition Over Inheritance
//
// What:    Build a class from smaller objects (HAS-A) instead of extending a parent (IS-A).
// Why:     You can mix behaviors freely, and swap them while the program runs.
// Spot it: Class names that combine features, like FlyingBowCharacter.
// Fix:     Put each behavior behind an interface, and give the class a field for it.
//
// Class count for 5 movements and 5 attacks:
// Inheritance: 5 x 5 = 25 classes (one for every combination)
// Composition: 5 + 5 = 10 classes (one for every behavior)
//
// Inheritance is still right for a true IS-A, like Dog is an Animal.

// BAD EXAMPLE: every combination needs its own class.
class BaseCharacter {}

class WalkingSwordCharacter extends BaseCharacter {
    public void move() {
        System.out.println("Walking...");
    }

    public void attack() {
        System.out.println("Attacking with a sword...");
    }
}

class WalkingBowCharacter extends BaseCharacter {
    // Same move() as WalkingSwordCharacter
    public void move() {
        System.out.println("Walking...");
    }

    public void attack() {
        System.out.println("Attacking with a bow...");
    }
}

class FlyingSwordCharacter extends BaseCharacter {
    public void move() {
        System.out.println("Flying...");
    }

    // Same attack() as WalkingSwordCharacter
    public void attack() {
        System.out.println("Attacking with a sword...");
    }
}

class FlyingBowCharacter extends BaseCharacter {
    // Both methods are copies. Moving one into BaseCharacter does not help,
    // because not every character flies or uses a bow.
    public void move() {
        System.out.println("Flying...");
    }

    public void attack() {
        System.out.println("Attacking with a bow...");
    }
}

// GOOD EXAMPLE: one class per behavior, combined inside GameCharacter.
interface Movement {
    void move();
}

interface Attack {
    void attack();
}

// Movements. To add swimming, write one new class here.
class Walking implements Movement {
    @Override
    public void move() {
        System.out.println("Walking...");
    }
}

class Flying implements Movement {
    @Override
    public void move() {
        System.out.println("Flying...");
    }
}

// Attacks. To add magic, write one new class here.
class SwordAttack implements Attack {
    @Override
    public void attack() {
        System.out.println("Attacking with a sword...");
    }
}

class BowAttack implements Attack {
    @Override
    public void attack() {
        System.out.println("Attacking with a bow...");
    }
}

// HAS-A movement and HAS-A attack. It does not change when new ones are added.
class GameCharacter {
    private final Movement movement;
    private Attack attack; // not final, so it can be swapped

    public GameCharacter(Movement movement, Attack attack) {
        this.movement = movement;
        this.attack = attack;
    }

    // Inheritance cannot do this: an object cannot change its class while running.
    // Swapping behavior like this is the idea behind the Strategy pattern.
    public void setAttack(Attack attack) {
        this.attack = attack;
    }

    public void performMove() {
        movement.move();
    }

    public void performAttack() {
        attack.attack();
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Inheritance: a fixed combination ---");
        FlyingSwordCharacter fixedCharacter = new FlyingSwordCharacter();
        fixedCharacter.move();
        fixedCharacter.attack();

        System.out.println("\n--- Composition: pick any combination ---");
        GameCharacter hero = new GameCharacter(new Flying(), new SwordAttack());
        hero.performMove();
        hero.performAttack();

        System.out.println("\n--- Composition: same hero, new attack ---");
        hero.setAttack(new BowAttack());
        hero.performMove();
        hero.performAttack();
    }
}
