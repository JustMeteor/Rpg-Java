package entities;

import items.Inventory;
import items.Item.Sword;
import mechanics.Quests;

import java.util.Random;

import static items.Inventory.*;
import static items.Item.Potion.*;
import static mechanics.Combat.combatLog;
import static mechanics.GameObject.player;
import static mechanics.Quests.QuestK.kQuest;
import static util.Error.notFoundNum;
import static util.Input.*;

public class Entity {
 static Random random = new Random();
 protected String name;
 protected int maxHp;
 protected int hp;
 protected int dmg;
 protected int krit;
 protected int defence;

 public Entity(String name,int maxHp,int hp,int dmg,int krit,int defence){
  this.name = name;
  this.maxHp = maxHp;
  this.hp = hp;
  this.dmg = dmg;
  this.krit = krit;
  this.defence = defence;
 }
 public String getName(){return name;}
 public int getHp(){return hp;}
 public void setHp(int amount)throws InterruptedException{
  int freeHp = maxHp - hp;
  if(amount <= freeHp && amount > 0){
   hp += amount;
   return;
  }else if(amount > freeHp){hp = maxHp;}
  if(amount < 0){hp += amount;}
  if(this instanceof Player player && player.hp < 1){clear();Thread.sleep(3000);System.out.print("Ты умер");System.exit(0);}
 }
 public int getMaxHp(){return maxHp;}
 public void setDmg(Sword sword){dmg = sword.getDmg();}
 public void setDefence(Armor armor){defence = armor.getDefence();}

 public void stats(int y){
  System.out.print("\u001B[" + y + ";2H");
  System.out.print("                                                          ");
  System.out.print("\u001B[" + y + ";2H");
  System.out.print(name + "[Хп:" + hp + ";Дмг:" + dmg + ";Защита:" + defence + ";Крит шанс:" + krit + "%]");
 }

 public static void attack(Entity entityAtk,Entity entityDef)throws InterruptedException{
  int totalDmg = entityAtk.dmg;
  int reward = random.nextInt(entityDef.maxHp,entityDef.maxHp * 2 + 1);
  double procent = 100.0 / entityAtk.krit + 1.0;
  if(random.nextInt( (int) Math.ceil(procent)) == 1){totalDmg += entityAtk.dmg;}

  if(totalDmg - entityDef.defence >= 1){totalDmg -= entityDef.defence;
  }else{totalDmg = 1;}
    entityDef.hp -= totalDmg;
    if(entityDef instanceof Player player && player.hp < 1) {clear();System.out.println("Ты умер");System.exit(0);}
    if(entityAtk instanceof Player player && player.hp > 0){combatLog(player.getAttackWeaponInfo(totalDmg));}
    if(!(entityDef instanceof Player) && entityDef.hp < 1){combatLog("Ты убил:" + entityDef.name);combatLog("Награда:" + reward + "Монет");player.addMoney(reward);kQuest(entityDef.getName(),22);}
    if(!(entityAtk instanceof Player) && entityAtk.hp > 0){combatLog("Тебя атаковал:" + entityAtk.name + "[-" + totalDmg + "Хп]");}
 }

 public static class Player extends Entity{
  protected int balance;
  public Sword currentWeapon;
  public Armor currentArmor;
  public boolean isCombat;
  public String location;
  public String getWeaponInfo(){return currentWeapon == null ? "Кулаки[Дмг:5]" : currentWeapon.getName() + "[Дмг:" + dmg + "]"; }
  public String getAttackWeaponInfo(int dmg){return "Ты атаковал:" + (currentWeapon == null ? "Кулаками[-" + dmg + "Хп]" :  currentWeapon.getName() + "[-" + dmg + "Хп]");}
  public int getBalance(){return balance;}
  public void addMoney(int amount){if(amount > 0){balance += amount;}}
  public boolean spendMoney(int amount)throws InterruptedException{
   if(balance >= amount && amount > 0){
    balance -= amount;
    return true;
   }else{
       showText(20,"Недостаточно монет",1500);
   return false;}
  }

  public Player(int maxHp,int hp,int krit,int defence){
   super("player",maxHp,hp,5,krit,defence);
   balance = 0;
   isCombat = false;
  }


 @Override
 public void stats(int y){
         System.out.print("\u001B[" + y + ";20H");
         System.out.print("           ");
         System.out.print("\u001B[" + y + ";20H");
         System.out.print(balance);
         System.out.print("\u001B[" + y + ";5H");
         System.out.print("        ");
         System.out.print("\u001B[" + y + ";5H");
         System.out.print(hp);
     }

 public static void playerMenu(int inputUser)throws InterruptedException{
  switch(inputUser){
   case(8) -> {playerQuests();}
   case(9) -> {inventory();}
   default -> {notFoundNum(inputUser,0,19,2);clear();}
         }
     }

 private static void playerQuests()throws InterruptedException{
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
Quests.currentsQuests();
player.stats(15);
while(true){
 int inputUser = inputInt(22,2,19,2);
 if(inputUser == 0){clear(); break;}
 notFoundNum(inputUser,0,19,2);
         }
     }
private static void inventory()throws InterruptedException{
         clear();
         System.out.print("""
╔══════════════════════════════════════════════════════════╗\s
║                        Инвентарь                         ║\s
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
║Зелья[Чтобы использовать введите 1.1,а экипировать 1.2]:  ║\s
║                                                          ║\s
║                                                          ║\s
║                                                          ║\s
║Оружие[Чтобы экипировать введите 1.3]:                    ║\s                                                                 
║                                                          ║\s  
║Броня[Чтобы экипировать введите 1.4]:                     ║\s
║                                                          ║\s
║[0]Назад                                                  ║\s
╠══════════════════════════════════════════════════════════╣\s
║ХП:        Монеты:                                        ║\s                            
╠══════════════════════════════════════════════════════════╣\s
║                                                          ║\s
╠══════════════════════════════════════════════════════════╣\s
║                                                          ║\s
╚══════════════════════════════════════════════════════════╝\s              
                """);
         while(true){
             Inventory.showInventory(inventory,3,10);
             Inventory.showInventory(potionSlot,15,1);
             Inventory.showInventory(slotSword,19,1);
             Inventory.showInventory(slotArmor,21,1);
             player.stats(24);
             int[] num = inputInt2(28,2,26,2);
             int input1 = num[0];
             int input2 = 0;
             if(num.length == 2)input2 = num[1];
             int max = potionSlot.size() + 1;
             if(input1 > 0 && input1 <= inventory.size() && input2 == 2){
              if(inventory.get(input1 - 1) instanceof Potion potion && removeInventory(inventory,potion.getName(),1)){
                addInventory(potionSlot,3,potion,0,26);
                continue;
              }}
              if(input1 > 0 && input1 <= inventory.size() && input2 == 3){
                if(inventory.get(input1 - 1) instanceof Sword sword){
                    if(inventory.size() < 10 && removeInventory(inventory,sword.getName(),1)  ){
                    if(slotSword.isEmpty()){
                            slotSword.add(sword);
                            player.setDmg(sword);
                            player.currentWeapon = sword;
                            continue;
                    }
                    addInventory(inventory,10,slotSword.get(0),0,26);
                       slotSword.clear();
                       slotSword.add(sword);
                       player.setDmg(sword);
                       player.currentWeapon = sword;
                       continue;
                    }
                }}
             if(input1 > 0 && input1 <= inventory.size() && input2 == 4){
                 if(inventory.get(input1 - 1) instanceof Armor armor){
                     if(inventory.size() < 10 && removeInventory(inventory, armor.getName(),1)  ){
                         if(slotArmor.isEmpty()){
                             slotArmor.add(armor);
                             player.setDefence(armor);
                             player.currentArmor = armor;
                             continue;
                         }
                         addInventory(inventory,10,slotArmor.get(0),0,26);
                         slotArmor.clear();
                         slotArmor.add(armor);
                         player.setDefence(armor);
                         player.currentArmor = armor;
                         continue;
                     }
                 }}
             if(input2 == 1 || input2 == 2 || input2 == 3){usePotion(input1,26);continue;}
             if(input1 == 0){clear();break;}
             notFoundNum(input1, max, 26,2);
         }
     }
 }

    }

