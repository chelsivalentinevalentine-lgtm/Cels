public class Goblin extends Monster {

    // Constructor
    public Goblin(String name, int baseHp) {
        super(name, baseHp);
    }

    // Override method
    @Override
    public void monsterSound() {
        System.out.println("Kikikik! Goblin mengendap-endap!");
    }
}