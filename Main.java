package tamagochi;

import java.util.Scanner;

public class Main {

    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        Animal meuBichinho = null; 
        System.out.println("--- BEM-VINDO AO TAMAGOTCHI ---");
        System.out.println("Vamos criar o seu bixinho virtual!");

        
        int tipoEscolhido = 0;
        while (tipoEscolhido < 1 || tipoEscolhido > 3) {
            System.out.println("\nEscolha o tipo do seu animal:");
            System.out.println("1: Cachorro");
            System.out.println("2: Gato");
            System.out.println("3: Papagaio");
            System.out.print("Opção: ");
            tipoEscolhido = scanner.nextInt();
            scanner.nextLine(); 
        }

        System.out.print("\nQual será o nome dele? ");
        String nomeEscolhido = scanner.nextLine();

        switch (tipoEscolhido) {
            case 1:
                meuBichinho = new Cachorro(nomeEscolhido);
                break;
            case 2:
                meuBichinho = new Gato(nomeEscolhido);
                break;
            case 3:
                meuBichinho = new Papagaio(nomeEscolhido);
                break;
        }

        System.out.println("\nParabéns! " + meuBichinho.getNome() + " nasceu!");

        int escolhaMenu = -1;
        
        while (meuBichinho.estaVivo() && escolhaMenu != 0) {
            meuBichinho.mostrarStatus();
            
            System.out.println("O que deseja fazer com " + meuBichinho.getNome() + "?");
            System.out.println("1: Brincar");
            System.out.println("2: Comer");
            System.out.println("3: Dormir");
            System.out.println("4: Limpar (Higiene)");
            System.out.println("5: Cuidar (Saúde/Remédio)");
            System.out.println("0: Sair do Jogo");
            System.out.print("Escolha uma ação: ");
            
            escolhaMenu = scanner.nextInt();
            scanner.nextLine(); 

            switch (escolhaMenu) {
                case 1:
                    meuBichinho.brincar();
                    break;
                case 2:
                    meuBichinho.comer();
                    break;
                case 3:
                    meuBichinho.dormir();
                    break;
                case 4:
                    meuBichinho.limpar();
                    break;
                case 5:
                    meuBichinho.cuidar();
                    break;
                case 0:
                    System.out.println("A sair do jogo. Até à próxima!");
                    break;
                default:
                    System.out.println("Ação inválida. Tente novamente.");
            }
            
            if (meuBichinho.estaVivo() && escolhaMenu != 0) {
                meuBichinho.viver();
            }
        }
        
        if (!meuBichinho.estaVivo()) {
            System.out.println("Cuide melhor do seu próximo bixinho!");
        }

        scanner.close();
    }
}