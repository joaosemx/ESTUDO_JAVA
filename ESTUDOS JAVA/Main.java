import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Programa Iniciado!");
        System.out.println("insira o valor da compra");
        int valor = scanner.nextInt();
        System.out.println("Escolha uma opção de Pagamento:");
        System.out.println("1 - pagamento à vista pix!");
        System.out.println("2 - pagamento no débito!");
        System.out.println("3 - pagamento crédito 1x");
        System.out.println("4 - pagamento crédito 4x");
        System.out.println("5 - pagamento crédito 10x");
        int opcao2 = scanner.nextInt();
        int senha = 0;
        if(opcao2 == 1) {
            System.out.println("Você obterá um desconto de 15% do valor total do produto, deseja prosseguir? 1 - sim ; 2 - não");
            int opcaos1 = scanner.nextInt();
            double valor02 = valor*(0.15);
            double valornovo00 =  valor-valor02;
            
            if(opcaos1 == 1) {
                System.out.println("Novo valor :" + (valornovo00));
                System.out.println("Digite sua senha:");
                senha = scanner.nextInt();
                
                if(senha >= 4) { 
                   System.out.println("Pagamento concluído"); 
                } else {
                    System.out.println("Senha incorreta");
                    System.out.println("Insira novamente um senha de 4 digitos");
                    senha = scanner.nextInt();
                    System.out.println("Pagamento Concluído");
                }
            }

            
        }
    
        if(opcao2 == 2) {
                System.out.println("Você obterá um desconto de 12% do valor total do produto, deseja prosseguir? 1 - sim ; 2 - não");
                int opcaos3 = scanner.nextInt();
                double valor03 = valor*(0.12);
                double valor04 = valor-valor03;
                if(opcaos3 == 1) {
                    System.out.println("Novo valor:" + (valor04));
                    System.out.println("Digite a sua senha!");
                    senha = scanner.nextInt();
                    
                    while(senha < 1000 || senha > 9999) {
                        System.out.println("A senha deve ter 4 Digitos!");
                        System.out.println("Digite a senha novamente");
                        senha = scanner.nextInt();
                    }

                    System.out.println("Pagamento Conclúido");
                }
               
                
            }
            
        if(opcao2 == 3) {
            System.out.println("Deseja prosseguir? 1 - sim 2 - não");
            int sn = scanner.nextInt();

            if(sn == 1) {
                System.out.println("Digite a sua senha!");
                senha = scanner.nextInt();

                while(senha < 1000 || senha > 9999) {
                    System.out.println("A senha deve ter 4 digitos");
                    System.out.println("Digite a senha novamente");
                    senha = scanner.nextInt();
                }

                System.out.println("Pagamento conclúido!");
                scanner.close();
            }
        } 
        if(opcao2 == 4) {
            System.out.println("Você terá um acréscimo de 5% no valor total, deseja prosseguir? 1- sim 2- não");
            int sn1 = scanner.nextInt();
            double nvvalor = valor*(1.05);
            System.out.println("O novo valor será: " + nvvalor);

            if(sn1 == 1) {
                System.out.println("Digite a sua senha!");
                senha = scanner.nextInt();
            } while(senha < 1000 || senha > 9999) {
                System.out.println("A senha deve ter 4 digítos");
                System.out.println("Digite a senha novamente:");
                senha = scanner.nextInt();
            }
            System.out.println("Pagamento Concluído");

        } 
        if(opcao2 == 5) {
            System.out.println("Haverá um acréscimo de 10% no valor total? deseja prosseguir? 1 - sim 2 - não");
            int sn2 = scanner.nextInt();
            double valor5 = valor*(1.10);
            System.out.println("O novo valor será: " + valor5);


            if(sn2 == 1) {
                System.out.println("Digite a sua senha");
                senha = scanner.nextInt();

                while(senha < 1000 || senha > 9999) {
                    System.out.println("A senha deve ter 4 digítos");
                    System.out.println("Digite novamente a senha:");
                    senha = scanner.nextInt();
                } 
                System.out.println("Pagamento Conclúido");
            }

        }
        
        if(opcao2 > 5) {
            System.out.println("Escolha um opção válida");
            scanner.close();
        }
    }
}