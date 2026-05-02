public class Dragon extends Monster {

    // Atribut tambahan
    private int fireDamage;

    // Constructor
    public Dragon(String name, int baseHp, int fireDamage) {
        super(name, baseHp);
        this.fireDamage = fireDamage;
    }

    // Override method
    @Override
    public void monsterSound() {
        System.out.println("ROOAAR! Naga menyemburkan api dengan damage " + fireDamage + "!");
    }
}