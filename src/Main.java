public class Main {
    public static void main(String[] args) {
        int amountInitial = 700; // изначально на счету у клиента
        int amountReplenishment = 1000; // сумма поополнения
        int bonus; // количество бонусных рублей
        int finalAmount; // итоговое количество денег на счете клиента

        if (amountReplenishment >= 1000) {
            bonus = amountReplenishment / 100;
        } else {
            bonus = 0;
        }
        finalAmount = bonus + amountReplenishment + amountInitial;

        System.out.println("Клиент пополнил счёт на " + amountReplenishment + " рублей — бонус равен " + bonus + " рублям, итоговая сумма на счету клиента — " + finalAmount + " рублей");

    }
}