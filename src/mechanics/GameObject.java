package mechanics;
import entities.Entity;
import entities.Entity.Player;
import items.Item;
import items.Item.Sword;
import items.Item.Potion;
import items.Item.Armor;

public class GameObject {

 public static Player player = new Player(1000,1000,15,5);

 public static Entity goblin(){return new Entity("Гоблин",20,20,15,8,1);}

 public static Entity zombie(){return new Entity("Зомби",15,15,10,8,1);}

 public static Item wood(int amount){return new Item("Древесина",25,amount,12,6);}

 public static Item stone(int amount){return new Item("Камень",25,amount,16,8);}

 public static Item leaf(int amount){return new Item("Листок",25,amount,8,4);}

 public static Item stick(int amount){return new Item("Палка",25,amount,8,4);}

 public static Sword woodSword(){return new Sword("Деревянный меч",1,1,50,25,8);}

 public static Sword woodSword2(){return new Sword("Деревянный меч2",1,1,50,25,14);}

 public static Sword ironSword(){return new Sword("Железный меч",1,1,250,125,15);}

 public static Sword goldSword(){return new Sword("Золотой меч",1,1,750,325,30);}

 public static Potion healPotion(){return new Potion("Зелье здоровья",1,1,50,25,50);}

 public static Armor woodArmor(){return new Armor("Деревянная броня",1,1,200,100,7);}

 public static Armor ironArmor(){return new Armor("Железная броня",1,1,600,300,12);}

 public static Armor goldArmor(){return new Armor("Золотая броня",1,1,1500,750,18);}

}




