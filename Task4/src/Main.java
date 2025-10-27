import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int earnings = 0;
        int spendings = 0;


        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("""
                    Выберите операцию и введите её номер:
                    1. Добавить новый доход
                    2. Добавить новый расход
                    3. Выбрать систему налогообложения
                    """);

            String input = scanner.nextLine();
            if ("end".equalsIgnoreCase(input)) {
                System.out.println("Всего доброго");
                break;
            }

            int operation = Integer.parseInt(input);
            switch (operation) {
                case 1 -> {
                    System.out.println("Введите сумму дохода");
                    String moneyStr = scanner.nextLine();
                    int money = Integer.parseInt(moneyStr);
                    earnings += money;
                    System.out.println();
                }
                case 2 -> {
                    System.out.println("Введите ваши расходы");
                    String moneyExpenses = scanner.nextLine();
                    spendings += Integer.parseInt(moneyExpenses);
                    System.out.println();
                }
                case 3 -> {
                    int taxEarnings = taxOnIncome(earnings);
                    int taxEarningsMinusSpendings = taxEarningsMinusSpendings(earnings, spendings);

                    if (taxEarnings < taxEarningsMinusSpendings) {
                        System.out.println("Мы советуем вам УСН доходы");
                        System.out.println("Ваш налог составит: " + taxEarnings);
                        System.out.println("Налог в другой системе: " + taxEarningsMinusSpendings);
                        System.out.println("Экономия: " + (taxEarningsMinusSpendings - taxEarnings));
                        System.out.println();
                    }
                    if (taxEarningsMinusSpendings<taxEarnings){
                        System.out.println(" Мы советуем УСН доходы минус расходы");
                        System.out.println("Ваш налог составит: " + taxEarningsMinusSpendings);
                        System.out.println("Налог в другой системе: " + taxEarnings);
                        System.out.println("Экономия: " + (taxEarnings - taxEarningsMinusSpendings));
                        System.out.println();
                    }
                    if (taxEarningsMinusSpendings == taxEarnings){
                        System.out.println("Ваш налог составит: " + taxEarningsMinusSpendings );
                        System.out.println("Можете выбрать любую систему налогообложения");
                        System.out.println();
                    }

                }
                default ->{
                    System.out.println("Такой операции нет");
                    System.out.println();
                }

            }
        }
        System.out.println("Программа завершена!");
    }


    public static int taxEarningsMinusSpendings(int earnings, int spendings) {
        int tax = (earnings - spendings) * 15 / 100;
        if (tax >= 0) return tax;
        else return 0;
    }

    public static int taxOnIncome(int earnings) {
        int tax = earnings * 6 / 100;
        if (tax >= 0)
            return tax;
        else return 0;
    }

}