class Pokemon {
    private String name;
    private int health;
    private String type;
    private String[] attacks = new String[2];
    private int[] attackVals = new int[2];

    public Pokemon (String character) {
        this.name = character;
        if (name == "Pikachu") {
            health = 60; type = "Electric"; attacks = new String[] {"Thunderbolt", "Volt-Tackle"};
            attackVals = new int[] {30,40};
        } else if (name == "Charmander") {
            health = 60; type = "Fire"; attacks = new String[] {"Ember", "Scratch"};
            attackVals = new int[] {30,10};
        } else if (name == "Squirtle") {
            health = 60; type = "Water"; attacks = new String[] {"Water Gun", "Tackle"};
            attackVals = new int[] {30,10};
        } else if (name == "Bulbasuar") {
            health = 60; type = "Grass"; attacks = new String[] {"Razor Leaf", "Solar Beam"};
            attackVals = new int[] {30,40};
        } else if (name == "Eevee") {
            health = 60; type = "Normal"; attacks = new String[] {"Quick Attack", "Swift"};
            attackVals = new int[] {30,40};
        } else if (name == "Gengar") {
            health = 60; type = "Ghost"; attacks = new String[] {"Shadow Ball", "Phanton Force"};
            attackVals = new int[] {30,40};
        }

    }
    

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public String getType() {
        return type;
    }

    public String[] getAttacks() {
        return attacks;
    }

    public int[] getAttackVals() {
        return attackVals;
    }
    
    
    public void setName(String name) {
        this.name = name;
    }


    public void setHealth(int health) {
        this.health = health;
    }


    public void setType(String type) {
        this.type = type;
    }


    public void setAttacks(String[] attacks) {
        this.attacks = attacks;
    }


    public void setAttackVals(int[] attackVals) {
        this.attackVals = attackVals;
    }


    public String toString() {
        return ("\u001B[32m\u001B[40m" + name + ", Health: " + health + ", type: " + type +", attacks: " + attacks[0] + ", with hitpoints " + attackVals[0] + ", and "+ attacks[1] + ", with hitpoints " + attackVals[1] + ".");
    }
}
// class Pikachu implements Pokemon{
//     private name = "Pikachu";
//     private health = 60;
//     private type = "Electric"
//     private attacks = new String[2][2] {{"Thunderbolt", "30"}, {"Volt-Tackle","40"}};

// }
// class Charmander implements Pokemon{
//     private name = "Charmander";
//     private health = 60;
//     private type = "Fire";
//     private attacks = new String[2][2] {{"Ember", "30"}, {"Scratch", "10"}};
// }

// class Squirtle implements Pokemon{
//     private name = "Squirtle";
//     private health = 60;
//     private type = "Water";
//     private attacks = new String[2][2] {{"Water Gun", "30"}, {"Tackle", "10"}};
// }
// class Bulbasuar implements Pokemon{
//     private String name = "Bulbasuar";
//     private int health = 60;
//     private type = "Grass";
//     private attacks = new String[2][2] {{"Razor Leaf", "30"}, {"Solar Beam", "40"}};
// }

// class Eevee implements Pokemon{
//     private name = "Eevee";
//     private health = 60;
//     private type = "Normal";
//     private attacks = new String[2][2] {{"Quick Attack", "30"}, {"Swift", "40"}};
// }

// class Gengar implements Pokemon{
//     private name = "Gengar";
//     private health = 60;
//     private type = "Ghost";
//     private attacks = new String[2][2] {{"Shawdow Ball", "30"}, {"Phantom Force", "40"}};
// }