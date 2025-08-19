import java.util.Scanner;

public class Test{
    public static void main(String[] args){  
    Scanner ler = new Scanner(System.in);

    try{
        int x = ler.nextInt();
        int y = 100 /x;
        System.out.println("Resultado: "+y);

        }
        catch (ArithmeticException e){
            System.out.println("Operaçao Inválida!");
            System.out.println("\n Detalhe do erro:"+ e.getMessage());
        } 
    }   
}