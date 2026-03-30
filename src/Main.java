import java.util.*;

class NegativeNumberException extends  Exception{
    public NegativeNumberException(String message){
        super(message);
    }
}

class Main{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        while(true){
           try{
               System.out.print("Ввидите число: ");
               int userNum = in.nextInt();
               if(userNum < 0){
                   throw new NegativeNumberException("Число не может быть отрицательным.");
               }
               System.out.println(100/userNum);
               break;
           }
           catch (InputMismatchException e) {
               System.out.println("Ввод нечислового значения не возможен.");
               in.next();
           }
           catch (ArithmeticException e) {
               System.out.println("Деление на 0 не возможно.");
           }
           catch (NegativeNumberException e) {
               System.out.println(e.getMessage());
           }
        }
        in.close();
    }
}