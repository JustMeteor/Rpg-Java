package items;
import static mechanics.GameObject.*;
import static util.Input.*;
import static items.Inventory.potionSlot;
public class Item implements Cloneable {

  protected String name;
  protected int maxStack;
  protected int amount;
  protected int cost;
  protected int sale;
  public boolean isStack;

  public String getInfo(){return  "x" + amount + "." + name + "[Цена продажи:" + sale + "]";}
  public String getInfoShop(){return "x" + amount + "." + name + "[Цена покупки:" + cost + "]";}
  public String getName(){return name;}
  public int getSale(){return sale;}
  public int getCost(){return cost;}
  public int getAmount(){return amount;}

  public Item(String name,int maxStack,int amount,int cost,int sale){
      this.name = name;
      this.maxStack = maxStack;
      this.amount = amount;
      this.cost = cost;
      this.sale = sale;
      isStack = true;
  }
  @Override
  public Item clone(){
      try{
       return (Item) super.clone();
      }catch (CloneNotSupportedException e) {
          throw new AssertionError(e);}
  }

  public static class Sword extends Item{
   protected int dmg;
   public boolean sharpen;

   @Override
   public String getInfo(){return "x" + amount + "." + name + "[Урон:" + dmg + ";Наточен:" + (sharpen ? "Да" : "Нет") + ";Цена продажи:" + sale + "]";}
   @Override
   public String getInfoShop(){return name + "[Урон:" + dmg + ";Цена покупки:" + cost + "]";}
   public String getInfoBlacksmith(){return name + "[Урон:" + dmg + ";Наточен:" + (sharpen ? "Да" : "Нет") + ";Цена заточки:" +  (int) (cost / 2) + "]";}
   public int getDmg(){return dmg;}
   public void addDmg(int amount){
    if(amount > 0){dmg += amount;}
    if(amount < 0 && dmg - amount > 0){dmg += amount;}
   }
   public Sword(String name,int maxStack,int amount,int cost,int sale,int dmg){
    super(name,maxStack,amount,cost,sale);
    this.dmg = dmg;
    this.sharpen = false;
    this.isStack = false;
   }}

   public static class Potion extends Item{
    protected int healHp;

    @Override
    public String getInfo(){return name + "[Хил:" + healHp + "Хп;Цена продажи:" + sale + "]";}
    @Override
    public String getInfoShop(){return name + "[Хил:" + healHp + "Хп;Цена покупки:" + cost + "]";}
    public Potion(String name,int maxStack,int amount,int cost,int sale,int healHp){
     super(name,maxStack,amount,cost,sale);
     this.healHp = healHp;
    }

    public static void usePotion(int index,int y)throws InterruptedException{
     if(!(0 < index && index <= potionSlot.size())){showText(y,"Такого зелья не существует",2000);return;}
     if(player.getHp() == player.getMaxHp()){showText(y,"У тебя максимальное здоровье",2000);return;}
      player.setHp(potionSlot.get(index - 1).healHp);
      potionSlot.remove(index - 1);
     }

    }

   public static class Armor extends Item{
      protected int defence;
       @Override
       public String getInfo(){return name + "[Защита:" + defence + "Деф;Цена продажи:" + sale + "]";}
       @Override
       public String getInfoShop(){return name + "[Защита:" + defence + "Деф;Цена покупки:" + cost + "]";}
       public int getDefence(){return defence;}
      public Armor(String name,int maxStack,int amount,int cost,int sale,int defence){
          super(name,maxStack,amount,cost,sale);
          this.defence = defence;
      }


   }
}

