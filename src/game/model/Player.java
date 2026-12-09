package game.model;

public class Player {
    public static final String[] RACES = {"Human", "Orc", "Elf", "Vampire"};
    private String name;
    private int age;
    private String race;
    private int hp = 142;
    private int maxHp = 200;
    private int attack = 5;
    private int level = 1;
    private float xp = 0.0f;

    public Player(String name, int age, String race) {
        this.name = name;
        this.age = age;
        this.race = race;
    }

    public String getStatusVida() {
        if (hp > 150) {
            return "Alta";
        } else if (hp >= 70) {
            return "Média";
        } else {
            return "Crítica";
        }
    }

    public String ficha() {
        return "=== Ficha do Personagem ===\n" +
                "Nome: " + name + "\n" +
                "Idade: " + age + " anos\n" +
                "Raça: " + race + "\n" +
                "Nível: " + level + " (XP: " + xp + ")\n" +
                "HP: " + hp + " / " + maxHp + " (" + getStatusVida() + ")\n" +
                "Ataque: " + attack;
    }

    public int getHp() {
        return hp;
    }
}
