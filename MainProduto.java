
import java.util.Scanner;

public class MainProduto {
    public static void main(String[] args) {
        Produto coffee = new Produto("Melita", 37.5, 20259423, 1345, 1000);

        Scanner t = new Scanner(System.in);

        do { 

            int op;

            System.out.println("\n--------MENU--------");
            System.out.println("1 - Vender Produto");
            System.out.println("2 - Repor Estoque");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            op = t.nextInt();

            if(op == 1){

                System.out.print("Informe a quantidade a ser vendida: ");
                int quant = t.nextInt();
                System.out.print("Informe o desconto em porcentagem (0-100): ");
                int porcent = t.nextInt();
                if((porcent < 0) || (porcent > 100)){
                    System.out.println("Valor de porcentagem invalido!");        
                }else{
                    coffee.venderQuantidade(quant, porcent);
                }

            }else if(op == 2){

                System.out.print("Informe a quantidade a repor no Estoque: ");
                int repor = t.nextInt();

                coffee.reporQuantidade(repor);

            }else if(op == 3){

                System.out.println("Encerrando . . .");
                break;

            }else{

                System.out.println("Opção invalida");
            }

        } while (true);
    }
}
