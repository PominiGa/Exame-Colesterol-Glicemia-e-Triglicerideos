import java.util.Scanner;

class Exame {
    String nomePaciente;
    String tipoSanguineo;
    int anoNascimento;

    public Exame(String nomePaciente, String tipoSanguineo, int anoNascimento) {
        this.nomePaciente = nomePaciente;
        this.tipoSanguineo = tipoSanguineo;
        this.anoNascimento = anoNascimento;
    }
    public int calcularIdade() {
        int idade = 2025 - anoNascimento;
        return idade;
    }
}
