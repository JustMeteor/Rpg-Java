package mechanics;
import entities.Entity.*;
import java.util.ArrayList;
import static mechanics.GameObject.*;
import static util.Input.clearUpdate;
import static util.Input.showText;

public class Quests {
    static int currentId = 1;
    String name;
    int rewards;
    int idQ;
    boolean isCompleted;
     static ArrayList<Quests> qBase = new ArrayList<>();
     public static ArrayList<Quests> qGame = new ArrayList<>();
     static ArrayList<Quests> activeQ = new ArrayList<>();
static{
 qBase.add(new QuestV("Посетить лес",20,0,"forest",false));
 qBase.add(new QuestK("Убей 1 гоблинов",30,2,"Гоблин",1,false));
    qBase.add(new QuestK("Убей 1 зомби",30,2,"Зомби",1,false));
    qBase.add(new QuestV("Посетить замок",20,0,"Castle",false));
}
private Quests(String name,int rewards,int idQ,boolean isCompleted){
 this.name = name;
 this.rewards = rewards;
 this.idQ = idQ;
 this.isCompleted = isCompleted;
}

private static void checkDeleteQuests(Quests quest,int y)throws InterruptedException {
     if(quest.isCompleted){
      showText(y,"[✓]" + quest.name,2000);
      currentId++;
      activeQ.remove(quest);
}}

protected String progress(){return " ";}

 public static class QuestV extends Quests{
 String visitL;
 public QuestV(String name,int rewards,int idQ,String visitL,boolean isCompleted){
  super(name,rewards,idQ,isCompleted);
  this.visitL = visitL;
 }

 public static void qVisit(String location,int y)throws InterruptedException {
 for(int index = 0; index < activeQ.size();){
     if(activeQ.get(index) instanceof QuestV quest && quest.visitL.equals(location) ){
      player.addMoney(quest.rewards);
      quest.isCompleted = true;
      checkDeleteQuests(quest,y);
     }else{index++;}
 }
}

@Override
 protected String progress() {
    return isCompleted ? "Посетил" : "Еще не посетил";
}
}

public static class QuestK extends Quests{
    int totalK = 0;
    int countK;
    String nameK;
    public QuestK(String name,int rewards,int idQ,String nameK,int countK,boolean isCompleted){
        super(name,rewards,idQ,isCompleted);
        this.countK = countK;
        this.nameK = nameK;
    }

    public static void kQuest(String nameK,int y)throws InterruptedException{
     for(int index = 0;index < activeQ.size();){
         var quest = activeQ.get(index);
         if(quest instanceof QuestK questK && questK.nameK.equals(nameK)){
           questK.totalK ++;
           if(questK.totalK == questK.countK){
               player.addMoney(questK.rewards);
               questK.isCompleted = true;
               checkDeleteQuests(questK,y);
           }else{index++;}
         }
     }
    }
    @Override
    protected String progress(){return isCompleted ? "Выполнил" : totalK + "/" + countK; }
}

public static void availableQuests()throws InterruptedException {
 for(int index = 0; index < qBase.size();){
  if(qBase.get(index).idQ == 0 || qBase.get(index).idQ == currentId){
    qGame.add(qBase.get(index));
    qBase.remove(index);
  }else{index++;}
 }
 System.out.print("\u001B[3;1H");
 if(!qGame.isEmpty()){
 for(int index = 0; index < qGame.size();index++) {
     var quest = qGame.get(index);
     System.out.print("\033[1C");
     System.out.println("[" + (index + 1) + "]" + quest.name + "[Награда:" + quest.rewards + "]");
 }
 }else{System.out.print("\033[1C"); System.out.print("Доступных квестов нет!!!");}
}

public static void questAccept(int input)throws InterruptedException {
if(input > 0 && input <= qGame.size()){
  activeQ.add(qGame.get(input - 1));
  qGame.remove(input - 1);
}
clearUpdate(3,9,1);
availableQuests();
}

public static void currentsQuests()throws InterruptedException {
    System.out.print("\u001B[3;1H");
    if(!activeQ.isEmpty()){
for(Quests quest : activeQ) {
    System.out.print("\033[1C");
    System.out.println(quest.name + "[Прогресс" + ":" + quest.progress() + "]") ;
}
    }else{System.out.print("\033[1C"); System.out.print("Ни один квест не взят!!!");}
}
}
