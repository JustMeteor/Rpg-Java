package util;
public class Error {
 public static void notFoundNum(int inputUser, int notNum, int y, int x)throws InterruptedException{
if(inputUser > notNum || inputUser < 0) {
 System.out.print("\u001B["+ y +";"+ x +"H");
 System.out.print("Введен неверный символ");
 Thread.sleep(1000);
 System.out.print("\u001B["+ y +";"+ x +"H");
 System.out.print("                             ");
}}

 public static void notFoundNumExep(int inputUser, int notNum, int exep, int exep2, int y, int x)throws InterruptedException{
 if((inputUser > notNum || inputUser < 0) && inputUser != exep && inputUser != exep2) {
  System.out.print("\u001B["+ y +";"+ x +"H");
  System.out.print("Введен неверный символ");
  Thread.sleep(1000);
  System.out.print("\u001B["+ y +";"+ x +"H");
  System.out.print("                             ");
   }
 }}

