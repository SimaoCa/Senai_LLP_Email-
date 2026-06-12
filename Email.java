import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Email {

    public static int numUniqueEmails(String[] emails) {

        Set<String> emailsUnicos = new HashSet<>();

        for (String email : emails) {

            String[] partes = email.split("@");

            String local = partes[0];
            String dominio = partes[1];

            int posicaoMais = local.indexOf('+');

            if (posicaoMais != -1) {
                local = local.substring(0, posicaoMais);
            }

            local = local.replace(".", "");

            emailsUnicos.add(local + "@" + dominio);
        }

        return emailsUnicos.size();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos emails deseja informar? ");
        int quantidade = Integer.parseInt(sc.nextLine());

        String[] emails = new String[quantidade];

        for (int i = 0; i < quantidade; i++) {
            System.out.print("Email " + (i + 1) + ": ");
            emails[i] = sc.nextLine();
        }

        int resultado = numUniqueEmails(emails);

        System.out.println("Quantidade de emails únicos: " + resultado);

        sc.close();
    }
}