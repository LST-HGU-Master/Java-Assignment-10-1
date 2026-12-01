public class ProgA1 {

    public static void main(String arg[])
    {
        Hero hr = new Hero("ソウタ", 100);
        Cleric clr = new Cleric("ミナ",30, 4);
        Slime slm = new Slime('B');
        hr.attack(slm);
        clr.attack(slm);// MP: 4 -> 1 に減少、ダメージ4
        clr.attack(slm);// MP: 1 のため失敗
        slm.run();
        clr.run();
    }

}
