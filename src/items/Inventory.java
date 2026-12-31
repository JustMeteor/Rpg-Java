package items;
import static util.Input.*;
import java.util.ArrayList;
public class Inventory {

public static ArrayList<Item> inventory = new ArrayList<>();
public static ArrayList<Item.Potion> potionSlot = new ArrayList<>();
public static ArrayList<Item.Sword> slotSword = new ArrayList<>();
public static ArrayList<Item.Armor> slotArmor = new ArrayList<>();

public static <T extends Item> boolean addInventory(ArrayList<T> inventory,int maxSlot,T item,int count,int y)throws InterruptedException {
 int amount = (count > 0) ? count : item.amount;
 if(item.isStack){
  for(Item itemInv : inventory){
   if(item.name.equals(itemInv.name) && itemInv.maxStack > itemInv.amount){
    int freeSpace = itemInv.maxStack - itemInv.amount;
    if(freeSpace >= amount){
        itemInv.amount += amount;
      return true;
    }
    itemInv.amount = itemInv.maxStack;
    amount -= freeSpace;
   }
  }
 }
if(inventory.size() < maxSlot){
 T clone = (T) item.clone();
 clone.amount = amount;
 inventory.add(clone);
 return true;
}else{
    showText(y,"Инвентарь заполнен",1000);
    return false;
}
}

public static <T extends Item> boolean removeInventory(ArrayList<T> inventory,String itemName,int count)throws InterruptedException {
 int totalCount = 0;
for(Item itemInv : inventory){
 if(itemName.equals(itemInv.name)){
  totalCount += itemInv.amount;
 }}
if(totalCount < count){showText(19,"Недостаточно предметов",1500); return false;}
for(int index = 0;index < inventory.size();index++){
    if(count == 0){return true;}
if(itemName.equals(inventory.get(index).name)){
 if(inventory.get(index).amount - count > 0){
     inventory.get(index).amount -= count;
     return true;
 }else if(inventory.get(index).amount - count <= 0){
  count -= inventory.get(index).amount;
  inventory.remove(index);
  index--;
  if(count == 0){return true;}
 }

}}
return false;
}



public static <T extends Item> void showInventory(ArrayList<T> inventory,int y,int rows){
 clearUpdate(y,rows,0);
 System.out.print("\u001B[" + y + ";1H");
 if(inventory.isEmpty()){System.out.print("\033[1CПусто");return;}
 for(int index = 0;index < inventory.size();index++){
  var item = inventory.get(index);
  System.out.print("\033[1C");
  System.out.println((item instanceof Item.Potion && !inventory.contains(item)? "[" + (index + 1) + ".1]" : "[" + (index + 1) + "]") + item.getInfo());
}
}
 public static <T extends Item> void showShop(ArrayList<T> inventory,int y,int rows){
  clearUpdate(y,rows,0);
  System.out.print("\u001B[" + y + ";1H");
  if(inventory.isEmpty()){System.out.print("\033[1CМагазин пуст");return;}
  for(int index = 0;index < inventory.size();index++){
   var item = inventory.get(index);
   System.out.print("\033[1C");
   System.out.println("[" + (index + 1) + "]" + item.getInfoShop());
  }
 }

 public static void showBlacksmith(int y,int rows){
 clearUpdate(y,rows,0);
 int count = 0;
  System.out.print("\u001B[" + y + ";1H");
  if(inventory.isEmpty()){System.out.print("\033[1CНет оружия для заточки");return;}
  for(int index = 0;index < inventory.size();index++){
   var item = inventory.get(index);
   if(item instanceof Item.Sword sword){
    count++;
    System.out.print("\033[1C");
    System.out.println("[" + (index + 1) + "]" + sword.getInfoBlacksmith());
   }
  }
 }

}

