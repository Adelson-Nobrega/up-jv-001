void main() {

    LocalDate hoje = LocalDate.now();
    IO.println(hoje);
    LocalDate independencia = LocalDate.of(1822, 9, 7);
    IO.println(independencia);
    DayOfWeek diaDaSemana = independencia.getDayOfWeek();
    IO.println(diaDaSemana);

    LocalDate olimpiadas = LocalDate.parse("26/07/2024", DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    IO.println(olimpiadas);

    String sOlimpiadas = olimpiadas.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    IO.println(sOlimpiadas);

    String diaSemana = hoje.format(DateTimeFormatter.ofPattern("EEEE", Locale.of("pt", "BR")));
    IO.println(diaSemana);

    DayOfWeek diaHoje = LocalDate.now().getDayOfWeek();
    switch (diaHoje) {
        case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY:
            IO.println("Dia de Semana");
            break;
        case SATURDAY, SUNDAY:
            IO.println("Fim de Semana");
    }

    String[] herois = {"Hulk", "Homem-Aranha", "Thor", "Batman"};
    for (String heroi : herois) {
        IO.println(heroi);
    }

    int num = new Random().nextInt(10);
    int count = 0;
    while (num % 2 != 0) {
        num = new Random().nextInt(10);
        count++;
    }
    System.out.printf("%d é um número par. Foram %d interações", num, count);
}