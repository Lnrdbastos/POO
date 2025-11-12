package tamagochi;

public class Gato extends Animal {

    public Gato(String nome) {
        super(nome, "Gato");
    }

    @Override
    public void brincar() {
        System.out.println(getNome() + " olha para o laser na parede com interesse.");
        
        super.felicidade = limitarAtributo(super.felicidade + 10);
        super.energia = limitarAtributo(super.energia - 10);
        
        System.out.println("Felicidade +10, Energia -10");
        validar(); 
    }
}