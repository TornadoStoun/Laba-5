package Five;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


abstract class Character {
    private String name;
    private int health;
    protected Random random = new Random();

    public Character(String name, int health) {
        this.name = name;
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = Math.max(0, health); // Не даем здоровью уйти в минус
    }

    public boolean isAlive() {
        return health > 0;
    }

    public abstract void attack(Character target);
}

class Warrior extends Character {
    public Warrior(String name, int health) {
        super(name, health);
    }

    @Override
    public void attack(Character target) {
        int damage = 15;
        String targetType = (target instanceof Warrior) ? "Воина" : "Мага";
        boolean isCrit = false;

        if (random.nextInt(100) < 25) {
            damage *= 2;
            isCrit = true;
        }

        if (target instanceof Warrior) {
            damage = damage / 2;
        }

        System.out.println("Воин " + getName() + " атакует " + targetType + " " + target.getName() + "!"
                + (isCrit ? " [КРИТИЧЕСКИЙ УДАР!]" : "") + " Урон: " + damage + ".");

        target.setHealth(target.getHealth() - damage);
    }
}

class Mage extends Character {
    private int mana;
    private final int maxMana;

    public Mage(String name, int health, int mana) {
        super(name, health);
        this.mana = mana;
        this.maxMana = mana;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = Math.min(maxMana, mana);
    }

    @Override
    public void attack(Character target) {
        if (mana < 10) {
            setMana(mana + 6);
            System.out.println("Маг " + getName() + " не может атаковать: мало маны! Медитация: +6 маны (теперь: " + mana + ").");
            return;
        }

        int damage = random.nextInt(16) + 10;
        mana -= 10;
        String targetType = (target instanceof Warrior) ? "Воина" : "Мага";

        System.out.println("Маг " + getName() + " атакует " + targetType + " " + target.getName() + "! Урон: " + damage + " (осталось маны: " + mana + ").");
        target.setHealth(target.getHealth() - damage);
    }
}

class Arena {
    private static int totalBattles = 0;
    private ArrayList<Character> participants;
    private Random random = new Random();

    public Arena() {
        this.participants = new ArrayList<>();
    }

    public void addParticipant(Character c) {
        participants.add(c);
    }

    public static int getTotalBattles() {
        return totalBattles;
    }

    private List<Character> getAliveParticipants() {
        List<Character> alive = new ArrayList<>();
        for (Character c : participants) {
            if (c.isAlive()) {
                alive.add(c);
            }
        }
        return alive;
    }

    public void startBattle() {
        if (getAliveParticipants().size() < 2) {
            System.out.println("Недостаточно живых участников для начала боя!");
            return;
        }

        System.out.println("=== Бой начинается! ===");
        int turnIndex = 0;

        while (getAliveParticipants().size() >= 2) {
            Character attacker = participants.get(turnIndex % participants.size());
            turnIndex++;

            if (attacker.isAlive()) {
                List<Character> targets = new ArrayList<>();
                for (Character c : participants) {
                    if (c.isAlive() && c != attacker) {
                        targets.add(c);
                    }
                }

                if (targets.isEmpty()) {
                    break;
                }

                Character target = targets.get(random.nextInt(targets.size()));
                attacker.attack(target);

                if (!target.isAlive()) {
                    System.out.println(">>> " + target.getName() + " пал в бою.");
                }
            }

            if (turnIndex % participants.size() == 0) {
                totalBattles++;
            }
        }

        System.out.println("=== Бой окончен! ===");
    }

    public void printSurvivors() {
        List<Character> alive = getAliveParticipants();
        if (alive.isEmpty()) {
            System.out.println("Выживших нет.");
        } else {
            for (Character c : alive) {
                System.out.println("Победитель: " + c.getName() + " (осталось HP: " + c.getHealth() + ")!");
            }
        }
    }
}

public class Second_Task {
    public static void main(String[] args) {
        Warrior w1 = new Warrior("Atlas", 70);
        Warrior w2 = new Warrior("KingCrab", 70);
        Mage m1 = new Mage("Urbie", 45, 35);
        Mage m2 = new Mage("Ta samaya Pantera", 45, 35);

        Arena arena = new Arena();
        arena.addParticipant(w1);
        arena.addParticipant(w2);
        arena.addParticipant(m1);
        arena.addParticipant(m2);

        arena.startBattle();
        arena.printSurvivors();
        System.out.println("Общее количество раундов: " + Arena.getTotalBattles());
    }
}