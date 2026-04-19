import java.util.Random;
import java.util.Scanner;

public class guessing {
    public static void main() {
        Random random=new Random();
        Scanner scanner=new Scanner(System.in);
        System.out.println("JOGO DE ADIVINHAÇÃO");
        System.out.println("Tente acertar um numero entre 0 e 100");
        System.out.println("Voce tem 5 tentativas!");
        int numeroSecreto=random.nextInt(101);
        int contTentativa=1;
        while (true){
            System.out.println("Tentativa " + contTentativa + " de 5");
            System.out.print("Informe um valor: ");
            int valor=scanner.nextInt();
            contTentativa++;
            if (contTentativa>5||valor==numeroSecreto){
                if(valor==numeroSecreto){
                    System.out.println("PARABÉNS VOCÊ ACERTOU!!!");
                } else if (contTentativa>5) {
                    System.out.println("LOSER!!!");
                }
                break;

            }
            if (valor>numeroSecreto){
                System.out.println(valor+" é maior que o numero secreto");
            }else if (valor<numeroSecreto){
                System.out.println(valor+" é menor que o numero secreto");
            }
        }
        System.out.println("O número secreto era: "+numeroSecreto);
    }
}
