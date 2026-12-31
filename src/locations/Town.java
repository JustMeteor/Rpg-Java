package locations;
import entities.Entity.*;
import items.Inventory;
import items.Item;
import util.Menu;
import mechanics.Quests;

import java.util.ArrayList;
import java.util.Random;

import static main.Main.lastTime;
import static items.Inventory.*;
import static mechanics.GameObject.*;
import static util.Input.*;
import static util.Error.notFoundNum;
public class Town {
static{
    Menu.unlockL++;
    Menu.forest = "Лес";
}
public static void menusTown()throws InterruptedException{
    player.location = "Город";
    while(true){
     clear();
     Town.menuTown();
     player.stats(15);
     int inputUser = inputInt(22,2,19,2);
     if(inputUser == 0){clear();break;}
    switch(inputUser){
     case(1) -> shop();
     case(2) -> seller();
     case(3) -> blacksmith();
     case(4) -> questAMenu();
     case 8,9 -> Player.playerMenu(inputUser);
    default -> {notFoundNum(inputUser,5,19,2);clear();}
    }
}
}
private static void menuTown(){
    System.out.print("""
╔═════════════════════════════╗\s
║            Город            ║\s
║[1]Магазин                   ║\s
║[2]Скупщик                   ║\s
║[3]Кузнец                    ║\s
║[4]Квесты                    ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║                             ║\s                             
║[0]Назад                     ║\s
╠═════════════════════════════╣\s
║ХП:        Монеты:           ║\s
║[8]Квесты                    ║\s
║[9]Инвентарь                 ║\s                           
╠═════════════════════════════╣\s
║                             ║\s
╠═════════════════════════════╣\s
║∨∨∨                       ∨∨∨║\s
║                             ║\s
║∧∧∧                       ∧∧∧║\s
╚═════════════════════════════╝\s
""");}
private static void questAMenu()throws InterruptedException{;
    clear();
    System.out.print("""
╔══════════════════════════════════════════════════════════╗\s
║                          Квесты                          ║\s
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
║[0]Назад                                                  ║\s
╠══════════════════════════════════════════════════════════╣\s
║ХП:        Монеты:                                        ║\s
║                                                          ║\s
║                                                          ║\s                            
╠══════════════════════════════════════════════════════════╣\s
║                                                          ║\s
╠══════════════════════════════════════════════════════════╣\s
║∨∨∨                                                    ∨∨∨║\s
║                                                          ║\s
║∧∧∧                                                    ∧∧∧║\s
╚══════════════════════════════════════════════════════════╝\s              
                """);
 player.stats(15);
while(true){
 Quests.availableQuests();
 int inputUser = inputInt(22,2,19,2);
 if(inputUser == 0){clear(); break;}
 int max = Quests.qGame.size();
 Quests.questAccept(inputUser);
 notFoundNum(inputUser,max,19,2);
}
}

public static void seller()throws InterruptedException{
clear();
    System.out.print("""
╔══════════════════════════════════════════════════════════╗\s
║                          Скупщик                         ║\s
║Как продать:1 - Цифра предмета,2 - Колво прод. предмета   ║\s
║Например:1.10                                             ║\s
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
║[0]Назад                                                  ║\s
╠══════════════════════════════════════════════════════════╣\s
║ХП:        Монеты:                                        ║\s
║                                                          ║\s
║                                                          ║\s                            
╠══════════════════════════════════════════════════════════╣\s
║                                                          ║\s
╠══════════════════════════════════════════════════════════╣\s
║∨∨∨                                                    ∨∨∨║\s
║                                                          ║\s
║∧∧∧                                                    ∧∧∧║\s
╚══════════════════════════════════════════════════════════╝\s              
                """);
 while(true){
  Inventory.showInventory(inventory,5,10);
  player.stats(17);
  int num[] = inputInt2(24,2,21,2);
  int input1 = num[0];
  int input2 = 0;
  int max = inventory.size();
  if(num.length == 2)input2 = num[1];
     if(input1 == 0){clear();break;}
  if(input2 > 0 && input1 > 0 && input1 <= inventory.size()){
   int sale = inventory.get(input1 - 1).getSale() * input2;
   if(removeInventory(inventory,inventory.get(input1 - 1).getName(),input2)){
   player.addMoney(sale);
  }}
  notFoundNum(input1,max,21,2);
 }
}

public static void shop()throws InterruptedException{
    ArrayList<Item> shop = new ArrayList<>();
 Random random = new Random();
 clear();
 System.out.print("""
         ╔══════════════════════════════════════════════════════════╗\s
         ║                         Магазин                          ║\s
         ║Как купить:1 - Цифра предмета,2 - Колво прод. предмета    ║\s
         ║Например:1.10                                             ║\s 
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
         ║                                                          ║\s
         ║[0]Назад                                                  ║\s
         ╠══════════════════════════════════════════════════════════╣\s
         ║ХП:        Монеты:                                        ║\s                           
         ╠══════════════════════════════════════════════════════════╣\s
         ║                                                          ║\s
         ╠══════════════════════════════════════════════════════════╣\s
         ║∨∨∨                                                    ∨∨∨║\s
         ║                                                          ║\s
         ║∧∧∧                                                    ∧∧∧║\s
         ╚══════════════════════════════════════════════════════════╝\s        
         """);
 int cooldownMillis = 120000;
 long currentTime = System.currentTimeMillis();
 if(currentTime - lastTime >= cooldownMillis){
    for(int i = 0;i < 8;i++){
     switch(random.nextInt(1,13)){
       case 1,2 -> shop.add(healPotion());
       case 3 -> shop.add(wood(10));
       case 4 -> shop.add(stone(5));
       case 5 -> shop.add(leaf(4));
       case 6 -> shop.add(stick(10));
       case 7 -> shop.add(woodSword());
       case 8 -> shop.add(ironSword());
       case 9 -> shop.add(goldSword());
       case 10 -> shop.add(woodArmor());
       case 11 -> shop.add(ironArmor());
       case 12 -> shop.add(goldArmor());
     }
    }
    lastTime = System.currentTimeMillis();
 }
 while(true){
 Inventory.showShop(shop,5,10);
 player.stats(18);
 int num[] = inputInt2(23,2,20,2);
 int input1 = num[0];
 int input2 = 0;
 if(num.length == 2)input2 = num[1];
 int max = shop.size();
 if(input1 == 0){clear(); break;}
 if(input2 > 0 && input1 > 0 && input1 <= shop.size()){
     var item = shop.get(input1 - 1);
     int cost = item.getCost() * input2;
     int countSale = input2;
     if(item.getAmount() >= input2 && player.getBalance() >= cost){
         if(addInventory(inventory,10,item,countSale,20)){
         removeInventory(shop,item.getName(),countSale);
         player.spendMoney(cost);
         showText(20,"Предмет успешно куплен",500);
     }}}
 notFoundNum(input1,max,20,2);
 }
}

public static void blacksmith()throws InterruptedException{
    ArrayList<Item.Sword> swords = new ArrayList<>();
    clear();
    System.out.print("""
         ╔══════════════════════════════════════════════════════════╗\s
         ║                          Кузнец                          ║\s
         ║Как наточить:1 - Цифра предмета                           ║\s
         ║Заточка прибавляет половину урона меча                    ║\s 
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
         ║                                                          ║\s
         ║[0]Назад                                                  ║\s
         ╠══════════════════════════════════════════════════════════╣\s
         ║ХП:        Монеты:                                        ║\s                           
         ╠══════════════════════════════════════════════════════════╣\s
         ║                                                          ║\s
         ╠══════════════════════════════════════════════════════════╣\s
         ║∨∨∨                                                    ∨∨∨║\s
         ║                                                          ║\s
         ║∧∧∧                                                    ∧∧∧║\s
         ╚══════════════════════════════════════════════════════════╝\s        
         """);
while(true){
 for(Item item : inventory){if(item instanceof Item.Sword sword){swords.add(sword);}}
 int max = swords.size();
 player.stats(18);
 showBlacksmith(5,10);
 int inputUser = inputInt(23,2,20,2);
 if(inputUser == 0){clear();swords.clear();break;}
 if(inputUser > 0 && inputUser <= swords.size()){
  var sword = swords.get(inputUser - 1);
  int cost = sword.getCost() / 2;
  if(!sword.sharpen){
    if(player.getBalance() >= cost){
      player.spendMoney(cost);
      sword.sharpen = true;
      sword.addDmg((int) (sword.getDmg() / 2));
      swords.clear();
    }else{showText(20,"Недостаточно монет",1000);swords.clear();}
  }else{showText(20,"Меч нельзя заточить",1000);swords.clear();}
  notFoundNum(inputUser,max,20,2);
  swords.clear();
 }
}
}

}
