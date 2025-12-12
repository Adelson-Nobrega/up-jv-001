import java.util.Scanner;

void main() {
    Scanner input = new Scanner(System.in);

    IO.println("Informe sua idade!");
    IO.print("Quantidade de anos: ");
    int anos = input.nextInt();
    IO.print("Quantidade de meses: ");
    int meses = input.nextInt();
    IO.print("Quantidade de dias: ");
    int dias = input.nextInt();

    int idadeEmDias = anos * 365 + meses * 30 + dias;

    IO.println("Sua idade total são " + idadeEmDias + " dias");

    input.close();
}
