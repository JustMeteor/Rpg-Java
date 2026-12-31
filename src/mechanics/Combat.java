package mechanics;
import entities.Entity;
import items.Item;

import java.util.Random;
import java.util.ArrayList;
import static entities.Entity.*;
import static items.Inventory.potionSlot;
import static items.Inventory.showInventory;
import static items.Item.Potion.usePotion;
import static mechanics.GameObject.*;
import static util.Error.notFoundNum;
import static util.Input.*;

public class Combat {
  static Random random = new Random();
  public static ArrayList<String> combatLog = new ArrayList<>();

  public static void combatLog(String text){
      int size;
   if(combatLog.size() == 7){clearUpdate(3,2 + combatLog.size());combatLog.clear();}
   size =  3 + combatLog.size();
   combatLog.add(text);
   System.out.print("\u001B[" + size + ";2H");
   System.out.print(text);
  }

  public static void readCombatLog(){
   for(String text : combatLog){
       System.out.print("\u001B[3;1H");
       System.out.print(text);
   }
  }
    public static void showPotionInCombat(ArrayList<Item.Potion> inventory, int y, int rows){
        clearUpdate(y,rows,0);
        System.out.print("\u001B[" + y + ";1H");
        if(inventory.isEmpty()){System.out.print("\033[1CПусто");return;}
        for(int index = 0;index < inventory.size();index++){
            var item = inventory.get(index);
            System.out.print("\033[1C");
            System.out.println("[" + (index + 2) + "]" + item.getInfo());
        }
    }

  public static void battle(Entity enemy1,Entity enemy2)throws InterruptedException{
   Entity enemy  = random.nextInt(2) == 0 ? enemy1 : enemy2;
   enemy.stats(12);
    while(enemy.getHp() > 0){
    int inputUser = inputInt(25,2,22,2);
     if(inputUser == 0){player.setHp(-10);showText(22,"Ты сбежал",2000);combatLog.clear();clear();return;}
     if(inputUser == 2 || inputUser == 3 ||inputUser == 4){
         usePotion(inputUser - 1,22);
         showPotionInCombat(potionSlot,15,3);
         player.stats(20);
     }
      if(inputUser == 1){
       attack(player,enemy);
       attack(enemy,player);
       player.stats(20);
       if(enemy.getHp() > 0){enemy.stats(12);}else{System.out.print("\u001B[12;2H");System.out.print("                                                          ");
        notFoundNum(inputUser,1,22,2);
       }}}
      Thread.sleep(3000);
      combatLog.clear();
  }

  public static void combat(Entity enemy1,Entity enemy2)throws InterruptedException{
   clear();
      System.out.print("""
╔══════════════════════════════════════════════════════════╗\s
║                         %-33s║\s
║                                                          ║\s
║                                                          ║\s
║                                                          ║\s
║                                                          ║\s
║                                                          ║\s
║                                                          ║\s
║                                                          ║\s
║                                                          ║\s
║                                                          ║\s
║                                                          ║\s
║%-58s║\s
║Зелья:                                                    ║\s
║                                                          ║\s
║                                                          ║\s
║                                                          ║\s
║[0]Сбежать[Хп:-10]  [1]Ударить                            ║\s
╠══════════════════════════════════════════════════════════╣\s
║ХП:        Монеты:                                        ║\s                           
╠══════════════════════════════════════════════════════════╣\s
║                                                          ║\s
╠══════════════════════════════════════════════════════════╣\s
║∨∨∨                                                    ∨∨∨║\s
║                                                          ║\s
║∧∧∧                                                    ∧∧∧║\s
╚══════════════════════════════════════════════════════════╝\s              
                """.formatted(player.location + "(Бой)","Оружие:" + player.getWeaponInfo()));
player.stats(20);
showPotionInCombat(potionSlot,15,3);
   switch(player.location){
    case("Лес") -> {battle(enemy1,enemy2);}
      }}
    }
