void main() {

    LocalDate hoje = LocalDate.now();
    IO.println("Hoje é " + hoje);

    IO.println("A data daqui a 15 dias será " + hoje.plusDays(15));

    DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    String hojeFormatado = hoje.format(formatador);

    IO.println(hojeFormatado);
}