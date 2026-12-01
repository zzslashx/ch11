public class Hero {

    private String name;
    private int Hp;
    private int power;
    private int maxHp;
    private static int count;

    public Hero(String n, int mH, int p) {
        name = n;
        Hp = mH;
        maxHp = mH;
        power = p;
        count++;
    }
    
    
    
    public String getName() {
        return name;
        
    }

    public int getHp() {
		
        return Hp;
        
    }

    public int getPower() {
        return power;
    }

    public static int getHeroCount() {
        return count;
    }

    public boolean isDefeated() {
        return Hp == 0;
        
    }

    public void takeDamage(int amount) {
        Hp = Hp - amount;
        if (Hp < 0) {
            Hp = 0;
        }
    }

    public void heal(int amount) {
        if (!isDefeated()) {
            Hp = Hp + amount;
            if (Hp > maxHp) {
                Hp = maxHp;
            }
        }
    }

    public boolean attack(Hero target) {
        if (isDefeated() || target.isDefeated() ) {
            return false;
        }
		target.takeDamage(power);
        return true;
    }

    public String toString() {
        if (isDefeated()) {
            return name + " [DEFEATED]";
        }
        return name + " [HP " + Hp + "/" + maxHp + "]";
    }
    
    
     public static void main(String[] args) {
        System.out.println(Hero.getHeroCount());
        Hero aria = new Hero("Aria", 20, 6);
        Hero jon = new Hero("Jon", 30, 9);
        System.out.println(Hero.getHeroCount());
        System.out.println(aria.attack(jon));
        System.out.println(jon);
        jon.attack(aria);
        jon.attack(aria);
        System.out.println(aria);
        aria.heal(50);
        System.out.println(aria);
        jon.attack(aria);
        jon.attack(aria);
        jon.attack(aria);
        System.out.println(aria);
        System.out.println(aria.attack(jon));
        aria.heal(10);
        System.out.println(aria.isDefeated());
        System.out.println(jon.attack(jon));
    }
    
    
}
