import java.sql.SQLException;

public static int executaDivisao(int n1, Scanner scan) {
    IO.print("Digite um divisor para o primeiro número: ");
    int divisor = scan.nextInt();
    if (divisor == 0) {
        throw new ProibidoDividirPorZero();
    }
    return n1 / divisor;
}

void main() {

    //Mãe das exceções
    Throwable t;

    //Herdam de Throwable
    Error e;
    Exception ex;

    //Exemplos de exceções checadas (devemos tratá-las)
    IOException ex1;
    SQLException ex2;

    //Exemplos de exceção não checada (erros não esperados e não é obrigatório o tratamento)
    RuntimeException rex;
    NullPointerException npe; //Herda de RuntimeException
    IllegalArgumentException iae; //Herda de RuntimeException

    try (Scanner input = new Scanner(System.in);) {
        IO.print("Digite um número inteiro: ");
        int numero = input.nextInt();
        int resultado = executaDivisao(numero, input);
        IO.print("\nResultado: " + resultado);
    } catch (ProibidoDividirPorZero e1) {
        IO.println(e1.getMessage());
    } catch (InputMismatchException e2) {
        IO.println("\nErro: Número digitado não é inteiro!");
    }
}