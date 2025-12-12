void main() {

    Scanner input = new Scanner(System.in);

    IO.print("Informe uma data no formato yyyy-mm-dd: ");
    String data1 = input.nextLine();
    IO.print("Informe uma data posterior no formato yyyy-mm-dd: ");
    String data2 = input.nextLine();

    LocalDate d1 = LocalDate.parse(data1);
    LocalDate d2 = LocalDate.parse(data2);

    long dias = ChronoUnit.DAYS.between(d1, d2);

    IO.println("A quantidade de dias entre as duas datas é: " + dias);

    input.close();
}