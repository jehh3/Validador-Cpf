import java.util.Scanner;

public class Validador {

    public static boolean validarCPF(String cpf) {
        if (cpf == null) return false;
        cpf = cpf.trim();
        cpf = cpf.replace(".", "").replace("-", "");
        if (!cpf.matches("\\d{11}")) return false;
        if (cpf.chars().distinct().count() == 1) return false;

        int soma1 = 0;
        for (int i = 0; i < 9; i++) {
            soma1 += (cpf.charAt(i) - '0') * (10 - i);
        }
        int r1 = soma1 % 11;
        int dv1 = (r1 < 2) ? 0 : (11 - r1);

        int soma2 = 0;
        for (int i = 0; i < 9; i++) {
            soma2 += (cpf.charAt(i) - '0') * (11 - i);
        }
        soma2 += dv1 * 2;
        int r2 = soma2 % 11;
        int dv2 = (r2 < 2) ? 0 : (11 - r2);

        return dv1 == (cpf.charAt(9) - '0') && dv2 == (cpf.charAt(10) - '0');
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o CPF: ");
        String cpf = sc.nextLine();
        if (validarCPF(cpf)) {
            System.out.println("CPF válido!");
        } else {
            System.out.println("CPF inválido!");
        }
        sc.close();
    }
}