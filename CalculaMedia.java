public class CalculaMedia {
    public static void main(String[] args) {
        double[] notas = {7.5, 9.0, 10, 9.5};
        double soma = 0;
        
        for (double nota : notas) {
            soma += nota;
        }
        
        double media = soma / notas.length;
        System.out.println("a média do aluno é: " + media);
    }
}