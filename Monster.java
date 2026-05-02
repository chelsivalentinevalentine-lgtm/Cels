public class Monster {

    // Atribut protected
    protected String name;
    protected int baseHp;

    // Constructor
    public Monster(String name, int baseHp) {
        this.name = name;
        this.baseHp = baseHp;
    }

    // Method
    public void monsterSound() {
        System.out.println("Grooaarrr! Monster mendekat!");
    }
}