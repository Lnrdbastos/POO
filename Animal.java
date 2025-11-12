package tamagochi;

public abstract class Animal {

    private String nome;
    private String tipo;
    protected int energia;    
    private int saude;      
    protected int felicidade; 
    protected int higiene;    
    private boolean vivo;  

    public Animal(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
        
        this.energia = 50;
        this.saude = 50;
        this.felicidade = 50;
        this.higiene = 50;
        this.vivo = true;
    }


   
    public abstract void brincar();

    public void comer() {
        if (!this.vivo) return;
        System.out.println(this.nome + " está a comer a sua ração favorita!");
        this.energia = limitarAtributo(this.energia + 15);
        this.saude = limitarAtributo(this.saude + 5);
        this.higiene = limitarAtributo(this.higiene - 10);
        System.out.println("Energia +15, Saúde +5, Higiene -10");
        validar();
    }

    public void dormir() {
        if (!this.vivo) return;
        System.out.println(this.nome + " foi dormir... ZzzZzZ...");
        this.energia = limitarAtributo(this.energia + 70); 
        this.felicidade = limitarAtributo(this.felicidade - 10);
        System.out.println("Energia +70, Felicidade -10");
        validar();
    }

    public void limpar() {
        if (!this.vivo) return;
        System.out.println("Hora do banho! " + this.nome + " está limpinho.");
        this.higiene = limitarAtributo(this.higiene + 50);
        this.felicidade = limitarAtributo(this.felicidade - 15); 
        this.saude = limitarAtributo(this.saude + 5);
        System.out.println("Higiene +50, Felicidade -15, Saúde +5");
        validar();
    }
    
    public void cuidar() {
        if (!this.vivo) return;
        System.out.println(this.nome + " tomou o remédio e foi ao veterinário.");
        this.saude = limitarAtributo(this.saude + 40);
        this.felicidade = limitarAtributo(this.felicidade - 20);
        this.energia = limitarAtributo(this.energia - 5);
        System.out.println("Saúde +40, Felicidade -20, Energia -5");
        validar();
    }


    public void viver() {
        if (!this.vivo) return;
        this.energia = limitarAtributo(this.energia - 5);
        this.saude = limitarAtributo(this.saude - 5);
        this.felicidade = limitarAtributo(this.felicidade - 5);
        this.higiene = limitarAtributo(this.higiene - 5);
        System.out.println("\n(O tempo passou... todos os atributos -5)");
        validar();
    }
    
    protected void validar() {
        if (!this.vivo) return;
        boolean penalidadeAplicada = false;

        if (this.energia <= 0) {
            System.out.println(this.nome + " está exausto! A sua saúde piora...");
            this.saude = limitarAtributo(this.saude - 15);
            penalidadeAplicada = true;
        }
        if (this.felicidade <= 0) {
            System.out.println(this.nome + " está muito infeliz e deprimido! A sua saúde piora...");
            this.saude = limitarAtributo(this.saude - 20); 
            penalidadeAplicada = true;
        }
        if (this.higiene <= 0) {
            System.out.println(this.nome + " está muito sujo! A sua saúde piora...");
            this.saude = limitarAtributo(this.saude - 10);
            penalidadeAplicada = true;
        }
        
        if(penalidadeAplicada) {
            System.out.println("Saúde atual (após penalidade): " + this.saude);
        }

        if (this.saude <= 0) {
            morrer();
        }
    }

    private void morrer() {
        this.saude = 0;
        this.vivo = false;
        System.out.println("----------------------------------------------------");
        System.out.println("Oh não! " + this.nome + " (o " + this.tipo + ") não resistiu...");
        System.out.println("GAME OVER");
        System.out.println("----------------------------------------------------");
    }

    public void mostrarStatus() {
        if (!this.vivo) return;
        System.out.println("\n--- STATUS DE " + this.nome.toUpperCase() + " (" + this.tipo + ") ---");
        System.out.println("Saúde: \t\t" + this.saude + "/100");
        System.out.println("Energia: \t" + this.energia + "/100");
        System.out.println("Felicidade: \t" + this.felicidade + "/100");
        System.out.println("Higiene: \t" + this.higiene + "/100");
        System.out.println("--------------------------------------");
    }
    
    protected int limitarAtributo(int valor) {
        if (valor > 100) {
            return 100;
        }
        if (valor < 0) {
            return 0;
        }
        return valor;
    }

    public boolean estaVivo() {
        return vivo;
    }

    public String getNome() {
        return nome;
    }
}