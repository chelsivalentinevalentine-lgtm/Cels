public class Main {

    public static void main(String[] args) {

        // Membuat objek
        Goblin goblin1 = new Goblin("Goblin Hijau", 100);
        Dragon dragon1 = new Dragon("Naga Merah", 500, 200);

        // Memanggil method
        goblin1.monsterSound();
        dragon1.monsterSound();
    }
}