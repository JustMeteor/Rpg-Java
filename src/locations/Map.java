package locations;

import entities.Entity.Player;
import util.Menu;

import static mechanics.Combat.combat;
import static mechanics.GameObject.player;
import static util.Error.notFoundNum;
import static util.Input.clear;
import static util.Input.inputInt;

public class Map {
    public static void map()throws InterruptedException {
        while(true){
        Menu.map();
        player.stats(15);
        int inputUser2 = inputInt(22,2,19,2);
        if(inputUser2 == 0){clear();break;}
        switch(inputUser2){//Карта
            case(1) -> {/*util.Menu.loadingScreen("Ты идешь в город")*/ ;Town.menusTown();}//Город
            case(2) -> Forest.caseForest(inputUser2);//Лес}
            case 8,9 -> Player.playerMenu(inputUser2);//Хп и Монеты
            default -> {notFoundNum(inputUser2,Menu.unlockL,19,2);clear();}}}}
    }
