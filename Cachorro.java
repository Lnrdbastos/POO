package tamagochi;

public class Cachorro extends Animal {

    public Cachorro(String nome) {
        super(nome, "Cachorro");
    }

    @Override
    public void brincar() {
        System.out.println("Você joga a bolinha e " + getNome() + " corre feliz!");
        
        int novaFelicidade = limitarAtributo(super.felicidade + 20);
        int novaEnergia = limitarAtributo(super.energia - 15);
        int novaHigiene = limitarAtributo(super.higiene - 10);
        
        super.felicidade = novaFelicidade;
        super.energia = novaEnergia;
        super.higiene = novaHigiene;
        
        System.out.println("Felicidade +20, Energia -15, Higiene -10");
        validar();
    }
}