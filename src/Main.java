public class Main {
    public static void main(String[] args) {
        System.out.println("Esse é o Screen Match");
        System.out.println("Filme: Top Gun: Maverick");

        int anoDeLancamento =  2022;
        System.out.println("Ano de lançamento do filme: " + anoDeLancamento);
        boolean incluidoNoPlano = true;
        float notaDoFilme = 8.0f;
        System.out.println("A nota do filme é: " + notaDoFilme);

        double media = (9.8 + 6.3 + 8.0) / 2;
        System.out.println("A média das avaliações é: " + media);

        String sinopse;
        sinopse = """
                Filme Top Gun
                Filme de aventura com galã dos anos 80
                Muito bom!
                Ano de lançamento: """ + anoDeLancamento;


        System.out.println(sinopse);
    }
}