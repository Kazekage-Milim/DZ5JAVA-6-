public class Main {
    public static void main(String[] args) {
        Weapon bossWeapon = new Weapon();
        bossWeapon.setType(WeaponType.SHUKAKU_SWORD);
        bossWeapon.setName("Tsukuyomi");
        Boss boss = new Boss();
        boss.setName("Juubi");
        boss.setHealth(5000);
        boss.setDamage(300);
        boss.setWeapon(bossWeapon);

        System.out.println(boss.printInfo());
        System.out.println("-------------------------");
        Weapon skeletonWeapon1 = new Weapon();
        skeletonWeapon1.setType(WeaponType.DARK_SPEAR);
        skeletonWeapon1.setName("Shadow Spear");

        Skeleton skeleton1 = new Skeleton();
        skeleton1.setName("Skeleton Warrior 1");
        skeleton1.setHealth(1500);
        skeleton1.setDamage(100);
        skeleton1.setWeapon(skeletonWeapon1);
        skeleton1.setNumberOfArrows(30);

        Weapon skeletonWeapon2 = new Weapon();
        skeletonWeapon2.setType(WeaponType.KURAMA_BOMB);
        skeletonWeapon2.setName("Kurama Bomb");

        Skeleton skeleton2 = new Skeleton();
        skeleton2.setName("Skeleton Warrior 2");
        skeleton2.setHealth(1200);
        skeleton2.setDamage(90);
        skeleton2.setWeapon(skeletonWeapon2);
        skeleton2.setNumberOfArrows(25);

        System.out.println(skeleton1.printInfo());
        System.out.println("-------------------------");
        System.out.println(skeleton2.printInfo());
    }
}
