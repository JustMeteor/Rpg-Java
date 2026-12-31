package locations;
import mechanics.Quests;
import util.Menu;
import items.Item;
import static mechanics.ExploreLocation.*;
import static mechanics.GameObject.*;

public class Forest {
    public static void caseForest(int inputUser)throws InterruptedException{
     if(Menu.unlockL >= 2){
        /*util.Menu.loadingScreen("Ты идешь в лес");*/
        Forest.menusForest();
    }else{
         System.out.print("\u001B[19;2H");
         System.out.print("Введен неверный символ");
         Thread.sleep(1000);
         System.out.print("\u001B[19;2H");
         System.out.print("                             ");
     }
    }
    public static void menusForest()throws InterruptedException {
        Item[] loot = {wood(2),leaf(3),stone(1),stick(4)};
        Quests.QuestV.qVisit("forest",19);
        player.location = "Лес";
        explore(loot,goblin(),zombie());
    }
}
