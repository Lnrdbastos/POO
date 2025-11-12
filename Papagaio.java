package tamagochi;

public class Papagaio extends Animal {

    public Papagaio(String nome) {
        super(nome, "Papagaio");
    }


    @Override
    public void brincar() {
        System.out.println(getNome() + " aprende uma palavra nova e repete: 'Java é fixe!'");
        
        super.felicidade = limitarAtributo(super.felicidade + 15);
        super.energia = limitarAtributo(super.energia - 5);
        
        System.out.println("Felicidade +15, Energia -5");
        validar();
    }
}