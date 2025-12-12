void main() {

    Scanner input = new Scanner(System.in);

    IO.println("CÁLCULO DA MÉDIA");
    IO.print("Informe a primeira nota: ");
    double nota1 = input.nextDouble();
    IO.print("Informe a segunda nota: ");
    double nota2 = input.nextDouble();
    IO.print("Informe a terceira nota: ");
    double nota3 = input.nextDouble();

    double media = (nota1 + nota2 + nota3)/3;

    System.out.printf("\nMédia aritmética: %.2f", media);

    input.close();
}