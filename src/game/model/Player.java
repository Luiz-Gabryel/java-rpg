package game.model;

public class Player {
    public String name = "Aster";
    public int age = 17;
    public int hp = 50;
    public boolean human = true;

    public String hello() {
        return "Hello " + name + ", you have " + age + " years. " + "HP: " + hp;
    }

}
