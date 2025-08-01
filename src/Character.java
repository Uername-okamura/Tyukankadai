public abstract class Character implements Creature {
    String name;
    int hp;
    public Character(String input_name) {
        name = input_name;
        hp = 100;
    }

    public abstract void attack();
    public abstract void skill(Hero hero);
    public void protect(){
        System.out.println(this.name + "は、まもりのたいせいにはいった！");
    }
}

