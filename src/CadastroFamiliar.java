import java.util.Scanner;

public class CadastroFamiliar {
    public static void main(String[] args) {

     Scanner scanner = new Scanner(System.in);

     System.out.println("Cadastro Familiar");

     System.out.print("Digite o seu nome completo: ");
     String nomeUsuario = scanner.nextLine();

     System.out.print("Digite a sua idade: ");
     int idade = scanner.nextInt();
     scanner.nextLine();

     System.out.print("Digite o nome completo da sua mãe: ");
     String nomeMae = scanner.nextLine();

     System.out.print("Digite o nome completo do seu pai: ");
     String nomePai = scanner.nextLine();

     System.out.println("Nome: " + nomeUsuario);
     System.out.println("Idade: " + idade);
     System.out.println("Nome da mãe: " + nomeMae);
     System.out.println("Nome do pai: " + nomePai);

     int tamanhoUsuario = nomeUsuario.replaceAll("\\s", "").length();
     int tamanhoMae = nomeMae.replaceAll("\\s", "").length();
     int tamanhoPai = nomePai.replaceAll("\\s", "").length();

     System.out.println("Seu nome tem: " + tamanhoUsuario + " letras.");
     System.out.println("O nome da sua mãe tem: " + tamanhoMae + " letras.");
     System.out.println("O nome do seu pai tem: " + tamanhoPai + " letras.");

        if (tamanhoUsuario > tamanhoMae) {
            System.out.println("\n Seu nome (" + tamanhoUsuario + " letras) é MAIOR que o nome da sua mãe (" + tamanhoMae + " letras).");
        } else if (tamanhoUsuario < tamanhoMae) {
            System.out.println("\n Seu nome (" + tamanhoUsuario + " letras) é MENOR que o nome da sua mãe (" + tamanhoMae + " letras).");
        } else {
            System.out.println("\n Seu nome e o nome da sua mãe têm o MESMO número de letras (" + tamanhoUsuario + " letras).");
        }
        if (tamanhoUsuario > tamanhoPai) {
            System.out.println("Seu nome (" + tamanhoUsuario + " letras) é MAIOR que o nome do seu pai (" + tamanhoPai + " letras).");
        } else if (tamanhoUsuario < tamanhoPai) {
            System.out.println("Seu nome (" + tamanhoUsuario + " letras) é MENOR que o nome do seu pai (" + tamanhoPai + " letras).");
        } else {
            System.out.println("Seu nome e o nome do seu pai têm o MESMO número de letras (" + tamanhoUsuario + " letras).");
        }
    }
}
