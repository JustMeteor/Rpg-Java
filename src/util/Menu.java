package util;

import java.util.Random;
import static util.Input.*;
import static util.Error.notFoundNum;
public class Menu {
    public static int unlockL = 1;
    public static String reset  = "\u001B[0m";
    public static String red    = "\u001B[31m";
    public static String green  = "\u001B[32m";
    public static String yellow = "\u001B[33m";
    public static String blue   = "\u001B[44m";
    public static String grey   = "\u001B[90m";
    public static String forest = "#$%@&?";
public static void loadingScreen(String text)throws InterruptedException{
    Random random = new Random();
int randomN = random.nextInt(5);
clear();
    System.out.println("""
╔═════════════════════════════╗\s         
║          Загрузка...        ║\s
║                             ║\s
║                             ║\s
╚═════════════════════════════╝\s
         """);
System.out.print("\u001B[4;2H");
System.out.print(text);
System.out.print("\u001B[3;2H");
for(int i = 1;i < 29;i++) {
 System.out.print("▒");
 System.out.flush();
 Thread.sleep((randomN + 1) * 1000 / 30);
 }
clear();}
public static void mainScreen(){
 System.out.println("""
╔═════════════════════════════╗\s
║%sCRPG JAVA%s                    ║\s
║[1]Начать игру               ║\s
║[2]Про игру                  ║\s
║[3]Автора                    ║\s
║[0]Выйти из игры             ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║                             ║\s
╠═════════════════════════════╣\s
║                             ║\s
╠═════════════════════════════╣\s
║∨∨∨                       ∨∨∨║\s
║                             ║\s
║∧∧∧                       ∧∧∧║\s
╚═════════════════════════════╝\s
""".formatted(blue,reset));
}
public static void autors()throws InterruptedException{
    clear();
    System.out.println("""
╔═════════════════════════════╗\s
║Автора:                      ║\s
║MeteorEXE/Just               ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║                             ║\s
║[0]Главное меню              ║\s
╠═════════════════════════════╣\s
║                             ║\s
╠═════════════════════════════╣\s
║∨∨∨                       ∨∨∨║\s
║                             ║\s
║∧∧∧                       ∧∧∧║\s
╚═════════════════════════════╝\s
""");
while(true){
 int inputUser = inputInt(18,2,15,2);
 if(inputUser == 0){clear(); break;}
 notFoundNum(inputUser,0,15,2);
}
}

public static void aboutGame()throws InterruptedException{
    clear();
    System.out.println("""
╔═════════════════════════════╗\s
║Игра от MeteorEXE/Just.      ║\s
║Опыта в разработке игр у меня║\s
║на данный момент нет.        ║\s
║Java изучаю меньше месяца    ║\s
║код может быть запутанным и  ║\s
║неэфективным не судите строго║\s
║В моментах из-за постоянных  ║\s
║ошибок я использовал ИИ      ║\s
║но в большинстве нет         ║\s
║                             ║\s
║                             ║\s
║[0]Главное меню              ║\s
╠═════════════════════════════╣\s
║                             ║\s
╠═════════════════════════════╣\s
║∨∨∨                       ∨∨∨║\s
║                             ║\s
║∧∧∧                       ∧∧∧║\s
╚═════════════════════════════╝\s
""");
while(true){
 int inputUser = inputInt(18,2,15,2);
 if(inputUser == 0){clear(); break;}
 notFoundNum(inputUser,0,15,2);
}
}

public static void map()throws InterruptedException{
    clear();
    System.out.println("""
╔═════════════════════════════╗\s
║Карта                        ║\s
║[1]%sГород%s                     ║\s
║[2]%s%-26s%s║\s                          
║                             ║\s
║                             ║\s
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
""".formatted(green,reset,yellow,forest,reset));
}
}


