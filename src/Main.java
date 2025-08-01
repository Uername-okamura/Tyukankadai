//TIP コードを<b>実行</b>するには、<shortcut actionId="Run"/> を押すか
// ガターの <icon src="AllIcons.Actions.Execute"/> アイコンをクリックします。
public class Main {
    public static void main(String[] args) {
        System.out.println("岡村　知哉")
        Hero hero1 = new Hero("サトシ");
        Hero hero2 = new Hero("タケシ");

        hero1.greeting();
        hero2.attack();
        hero1.skill(hero1);
        hero2.protect();
        hero1.escape();
    }
}

