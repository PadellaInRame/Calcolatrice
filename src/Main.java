import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("CALCOLATRICE");
        System.out.println("Primo numero: ");
        double primo = sc.nextDouble();
        System.out.println("Secundo numero: ");
        double secondo = sc.nextDouble();
        System.out.println("Operazione: ");
        String o = sc.next();
        double r=0;
        switch (o){
            case "+":
            r=primo+secondo;
            break;
            case "-":
                r=primo-secondo;
                break;
            case "/":
                r=primo/secondo;
                break;
            case "*":
                    r=primo*secondo;
                    break;
            case "%":
                r=primo%secondo;
                break;
        }
        System.out.println("Risultato: " + r);
    }
}