package ListaDeCarros;

public class Carro {
    public double valor;
    public String nome;
    public String cor;

    public void carro(String nome , String cor , double valor) {
        this.nome = nome;
        this.valor = valor;
        this.cor = cor;
    }

    public void imprimirCarros() {
        System.out.println("Carro " + Carro.this.nome + " de cor " + Carro.this.cor + " vale R$"
                + Carro.this.valor);
    }
}
