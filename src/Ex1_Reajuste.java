void main() {

    Scanner input = new Scanner(System.in);

    IO.print("Informe o saldo de sua conta: R$ ");
    double saldo = input.nextDouble();

    double novoSaldo = saldo * 1.01;

    System.out.printf("\nSaldo reajustado com 1 porcento: R$ %.2f", novoSaldo);

    input.close();
}