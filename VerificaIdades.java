public class VerificaIdades {
    public static void main(String[] args) {
        int[] idades = {17, 29, 11, 30, 50, 19, 12, 67, 13, 21};
        
        System.out.println("as idades maiores que 18 anos são: ");
        for (int idade : idades) {
            if (idade > 18) {
                System.out.println(idade);
            }
        }
    }
}
