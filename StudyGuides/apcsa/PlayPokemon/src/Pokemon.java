class Pokemon {
    private String name;
    private int health;
    private String type;
    private String[] attacks;
    private int[] attackVals;

    public Pokemon (String character) {
        this.name = character;
        System.out.println("name");
    }
    public String toString() {
        return ("Character: " + name + ", Health: " + health + ", type: " + type + ", attacks: " + attacks);
    }
}