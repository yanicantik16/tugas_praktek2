public class Main {
    public static void main(String[] args) {

        // Instansiasi objek Weapon
        Weapon pedangSakti = new Weapon();

        // Mengisi atribut objek
        pedangSakti.name = "Pedang Excalibur";
        pedangSakti.damage = 150;

        // Memanggil method showWeapon()
        pedangSakti.showWeapon();
    }
}