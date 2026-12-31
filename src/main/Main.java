package main;

import locations.Map;
import util.Menu;

import static items.Inventory.*;
import static mechanics.Debug.*;
import static mechanics.GameObject.*;
import static util.Input.*;
import static util.Error.notFoundNum;

public class Main {
 public static long lastTime = System.currentTimeMillis();
 public static void main(String[] args)throws InterruptedException {
  //addInventory(inventory,10,wood(15),15);
 // addInventory(inventory,10,stone(5),15);
  addInventory(inventory,10,healPotion(),0,15);
  addInventory(inventory,10,woodSword(),0,15);
  addInventory(inventory,10,woodSword2(),0,15);
while(true){
 Menu.mainScreen();
 int inputUser = inputInt(18,2,15,2);
 if(inputUser == 0){clear();break;}
switch(inputUser){//Главное меню
case(1) -> Map.map();
case(2) -> Menu.aboutGame();//Про игру
case(3) -> Menu.autors();//Автора
case(999) -> debug();
default -> {notFoundNum(inputUser,4,15,2);clear();}
}
}

 }}
