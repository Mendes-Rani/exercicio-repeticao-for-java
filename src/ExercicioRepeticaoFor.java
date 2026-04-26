/** Código simples para mostrar o uso do comando de repetição FOR, onde o usuário informa o valor inicial, o valor final e o passo, e o programa exibe os números de acordo com as informações fornecidas.
 *
 */

import java.util.Scanner;

public class ExercicioRepeticaoFor {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int i, f, p;

        System.out.print("Digite o valor inicial: ");
        i = teclado.nextInt();

        System.out.print("Digite o valor final: ");
        f = teclado.nextInt();

        System.out.print("Digite o valor do passo: ");
        p = teclado.nextInt();

        for(int c=i; c<=f; c+=p){
            System.out.println(c);
        }


    }
}
