package main;

import locations.Map;
import util.Menu;

import static mechanics.Debug.*;
import static util.Input.*;
import static util.Error.notFoundNum;

public class Main {
 public static long lastTime = System.currentTimeMillis();
 public static void main(String[] args)throws InterruptedException {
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
