//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class uc2 {
   public static void main(String args[]){
       if (args.length > 0) {
       String name = args[0];
       System.out.println("Hello, " + name + "! Welcome to the program.");
   } else {
       System.out.println("No name provided. Please run the program with your name as an argument.");
   }
   }
}