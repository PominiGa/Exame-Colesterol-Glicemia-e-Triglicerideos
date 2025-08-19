import java.util.Scanner;

class Colesterol extends Exame {
    double ldl;
    double hdl;
    char risco;

    public Colesterol(String nome, String tipo, int ano) {
        super(nome, tipo, ano);
    }

    public void cadastrarExame(Scanner scanner) {
        System.out.print("Digite o valor do HDL (mg/dL): ");
        hdl = scanner.nextDouble();
        System.out.print("Digite o valor do LDL (mg/dL): ");
        ldl = scanner.nextDouble();
        System.out.print("Digite o risco do paciente (B - baixo, M - médio, A - alto): ");
        risco = scanner.next().toUpperCase().charAt(0);
    }

    public String classificarResultado() {
        int idade = calcularIdade();

        String hdlResultado;
        if (idade <= 19) {
            if (hdl > 45) {
                hdlResultado = "HDL Bom";
            } else {
                hdlResultado = "HDL Ruim";
            }
        } else {
            if (hdl > 40) {
                hdlResultado = "HDL Bom";
            } else {
                hdlResultado = "HDL Ruim";
            }
        }

        String ldlResultado;
        if (risco == 'B') {
            if (ldl < 100) {
                ldlResultado = "LDL Adequado";
            } else {
                ldlResultado = "LDL Alto";
            }
        } else if (risco == 'M') {
            if (ldl < 70) {
                ldlResultado = "LDL Adequado";
            } else {
                ldlResultado = "LDL Alto";
            }
        } else if (risco == 'A') {
            if (ldl < 50) {
                ldlResultado = "LDL Adequado";
            } else {
                ldlResultado = "LDL Alto";
            }
        } else {
            ldlResultado = "Risco inválido";
        }

        return hdlResultado + " | " + ldlResultado;
    }

    public void mostrarResultado() {
        System.out.println("Exame de Colesterol - HDL: " + hdl + ", LDL: " + ldl + " - " + classificarResultado());
    }
}