package pasta10;



public class Pet {

    public String nome;
    public int idade;
    public String porte;
    public int peso;

    public int banho = 40;
    public int tosa = 60;
    public int tosa_Higienica = 60;
    public int banho_Tosa = 90;

    int bonus = 0;
    int quilo = 6;

    public Pet(String nome, int idade, String porte){
        this.nome = nome;
        this.idade = idade;
        this.porte = porte;
    }

    public void setPeso(int peso){
        this.peso = peso;
    }

    public void calcularPeso(){
        peso = peso * quilo;
    }

    public void calcularBonus(){
        if(idade > 0 && idade % 10 == 0){
            bonus = (idade / 10) * 6;
        }
    }

    public int precoBase(){
        return peso + bonus;
    }

}
