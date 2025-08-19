import java.util.Scanner;

class Triglicerideos extends Exame {
    public double valor;

    public Triglicerideos(String nome, String tipo, int ano) {
        super(nome, tipo, ano);
    }
    public void cadastrarExame(Scanner scanner) {
        System.out.print("Digite o valor dos Triglicerídeos (mg/dL): ");
        valor = scanner.nextDouble();
    }

    public String classificarResultado(){
        int idade = calcularIdade();

        if (idade <= 9) {
            if (valor < 75){
                return "Triglicerídeos Normais";
            }else {
                return "Triglicerídeos Altos";
            }
        }else if (idade <= 19) {
            if (valor < 90) {
                return "Triglicerídeos Normais";
            }else {
                return"Triglicerídeos Altos";
            }
        }else {
            if (valor < 150) {
                return "Triglicerídeos Normais";
            }else {
                return "Triglicerídeos Altos";
            }
        }
    }
    public void mostrarResultado() {
        System.out.println("Exame de Triglicerídeos: mg/dL - " + classificarResultado());
    }
}
