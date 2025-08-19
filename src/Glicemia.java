import java.util.Scanner;

class Glicemia extends Exame {
    double glicose;

    public Glicemia(String nome, String tipo, int ano) {
        super(nome, tipo, ano);

    }

    public void cadastrarExame(Scanner scanner) {
        System.out.print("Digite o valor da glicose (mg/dl): ");
        glicose = scanner.nextDouble();
    }

    public String classificarResultado() {
        if (glicose < 100) {
            return"Normoglicemia";
        }else if (glicose < 126) {
            return"Pré-Diabetes";
        }else {
            return "Diabetes";
        }
    }
    public void mostrarResultado() {
        System.out.print("Exame de Glicemia " + classificarResultado());
    }
}
