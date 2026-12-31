package util;

import java.util.Scanner;
import java.util.ArrayList;
public class Input {
 static Scanner scanner = new Scanner(System.in);

public static int inputInt(int iy, int ix, int ey, int ex)throws InterruptedException {
try{
 System.out.print("\u001B["+ iy +";"+ ix +"H");
 String inputUser = scanner.nextLine().trim();
 System.out.print("\u001B["+ iy +";"+ ix +"H");
 System.out.print("                             ");
int num = Integer.parseInt(inputUser);
return num;
}catch(NumberFormatException e){
 System.out.print("\u001B[" + ey + ";" + ex + "H");
 System.out.print("Введен неверный символ");
 Thread.sleep(1000);
 System.out.print("\u001B[" + ey + ";" + ex + "H");
 System.out.print("                             ");
 return -1;
}
}

public static int[] inputInt2(int iy,int ix,int ey,int ex)throws InterruptedException{
 int[] num = new int[2];
 try{
  System.out.print("\u001B["+ iy +";"+ ix +"H");
  String inputUser = scanner.nextLine().trim();
  System.out.print("\u001B["+ iy +";"+ ix +"H");
  System.out.print("                             ");
  String[] sWord = inputUser.split("\\.",2);
  num[0] = Integer.parseInt(sWord[0]);
  if(sWord.length == 2)num[1] = Integer.parseInt(sWord[1]);
  return num;
  }catch(NumberFormatException e){
  System.out.print("\u001B[" + ey + ";" + ex + "H");
  System.out.print("Введен неверный символ");
  Thread.sleep(1000);
  System.out.print("\u001B[" + ey + ";" + ex + "H");
  System.out.print("                             ");
  num[0] = -1;
  return num;
  }

}

public static void clear(){
 System.out.print("\u001B[H\u001B[0J");
 System.out.flush();
}

public static void clearUpdate(int y,int rows){
 for(int num = 1;num <= rows;num++){
 System.out.print("\u001B[" + y + ";2H");
 System.out.print("                             ");
 y++;
 }}
 public static void clearUpdate(int y,int rows,int var){
  for(int num = 1;num <= rows;num++){
   System.out.print("\u001B[" + y + ";2H");
   System.out.print("                                                          ");
   y++;
  }}

public static void showText(int y,String text,int milliSeconds)throws InterruptedException {
 System.out.print("\u001B[" + y + ";2H");
 System.out.print(text);
 Thread.sleep(milliSeconds);
 System.out.print("\u001B[" + y + ";2H");
 System.out.print("                             ");
 }
}
