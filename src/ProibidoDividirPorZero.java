public class ProibidoDividirPorZero extends RuntimeException{
    @Override
    public String getMessage() {
        return "\nErro: Não é possível dividir por zero!";
    }
}
