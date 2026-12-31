package mechanics;
import java.util.Random;
import static mechanics.GameObject.player;
import static util.Input.*;
import static util.Error.*;
import static mechanics.Combat.*;
import static items.Inventory.*;

import entities.Entity;
import items.Item;
import static util.Input.clear;

public class ExploreLocation {
    public static void explore(Item[] loot, Entity enemy1, Entity enemy2)throws InterruptedException{
        Random random = new Random();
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
         ║[1]Пойти дальше                                           ║\s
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
         """.formatted(player.location));
        while(true){
            player.stats(16);
            int inputUser = inputInt(21,2,18,2);
            if(inputUser == 0){clear(); break;}
            if(inputUser == 1){
             var item = loot[random.nextInt(loot.length - 1)];
             switch(random.nextInt(1, loot.length + 6)){
              case 1,2,3,4,5 -> {showText(18,"Ты идешь",500);combatLog("Ты ничего не нашел");}
              case 6 -> {
                  combatLog("На тебя напали!!!");
                  Thread.sleep(3000);
                  combat(enemy1,enemy2);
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
         ║[1]Пойти дальше                                           ║\s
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
         """.formatted(player.location));
                  readCombatLog();
                  }
              case 7 -> {showText(18,"Ты идешь",500);addInventory(inventory,10,item,item.getAmount(),18);combatLog("Ты нашел:" + item.getName());}
             }
            }
        notFoundNum(inputUser,1,18,2);
        }}}
