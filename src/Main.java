//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("1е задание: С помощью цикла while посчитайте, сколько месяцев потребуется, чтобы накопить 2 459 000 ");
        int monthSavings = 15000;
        int target = 2459000;
        int month = 0;
        while (monthSavings < target) {
            month++;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + monthSavings + " рублей");
            monthSavings += monthSavings;
        }
        System.out.println("Для накопления " + target + " потребуется " + month + " месяцев");

        System.out.println("2е задание: Выведите в одну строку через пробел числа от 1 до 10 с помощью цикла while.\n+ На следующей строке выведите числа в обратном порядке от 10 до 1 с помощью цикла for");
        int index = 1;
        while (index <= 10) {
            System.out.print(index + " ");
            index++;
        }
        System.out.println();// Переход на новую строчку
        for (int i = 10; i > 0; i--) {//ввожу переменную, чтобы избежать вывода значений, которые за пределами диапазона
            System.out.print(i + " ");
        }

        System.out.println("\n3е задание: Рассчитайте, какая численность населения будет через 10 лет в стране Y");
        int currentPopulation = 12000000;
        int annualBirthRatePer1000 = 17;
        int annualDeathRatePer1000 = 8;
        int annualNaturalGrowthPer1000 = (annualBirthRatePer1000 - annualDeathRatePer1000);//переменная естественного роста населения
        int years = 10;
        for (int year = 1; year <= years; year++) {
            currentPopulation += (currentPopulation * annualNaturalGrowthPer1000) / 1000;
            System.out.println("Год " + year + ", численность населения составляет " +
                    currentPopulation + " человек");
        }

        System.out.println("\n4е задание: Вычислите и выведите в консоль, сколько месяцев Василию нужно будет копить, чтобы собрать сумму в 12 миллионов рублей ");
        int currentSum = 15000;
        int perMonthPercentage = 7;
        int maxSavings = 12000000;
        int countMonth = 1;
        while (currentSum <= maxSavings) {
            currentSum += (currentSum / 100) * perMonthPercentage;
            System.out.println("Месяц " + countMonth + " сумма накоплений " + currentSum);
            countMonth++;
        }

        System.out.println("\n5е задание: Вывести только кратные 6 итерации из предыдущего кода ");
        currentSum = 15000;
        perMonthPercentage = 7;
        maxSavings = 12000000;
        countMonth = 1;
        while (currentSum <= maxSavings) {
            currentSum += (currentSum / 100) * perMonthPercentage;
            if (countMonth % 6 == 0) {
                System.out.println("Месяц " + countMonth + " сумма накоплений " + currentSum);
            }
            countMonth++;
        }

        System.out.println("\n6е задание: Выводить сумму накоплений за каждые полгода в течение 9 лет.");
        currentSum = 15000;
        perMonthPercentage = 7;
        countMonth = 1;
        int maxMonth = 9 * 12;
        while (countMonth <= maxMonth) {
            currentSum += (currentSum / 100) * perMonthPercentage;
            if (countMonth % 6 == 0) {
                System.out.println("Месяц " + countMonth + " сумма накоплений " + currentSum);
            }
            countMonth++;
        }

        System.out.println("7е задание: Выведите на каждую пятницу месяца (включая полученную) сообщение");
        int firstFridayMonth = 2;
        int daysInMonth = 31;
        int currentFriday = firstFridayMonth;
        while (currentFriday <= daysInMonth) {
            System.out.println("Сегодня пятница, " + currentFriday + "-е число. Необходимо подготовить отчет");
            currentFriday += 7;
        }

        System.out.println("8е задание: Астрономическое приложение, которое считает, когда над Землей пролетает комета");
        int currentYear = 2025;
        int firstCometYear = 79;
        int previousCometYear = currentYear - 200;
        int nextCometYear = currentYear + 100;
        int currentCometYear = firstCometYear;
        while (currentCometYear <= nextCometYear) {
            if (currentCometYear >= previousCometYear && currentCometYear <= nextCometYear)
                System.out.println(currentCometYear);
            currentCometYear += firstCometYear;
        }
    }
}