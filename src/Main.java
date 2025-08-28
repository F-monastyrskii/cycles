//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("\n1е задание: Все целые числа от 1 до 10 ");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        System.out.println("\n2е задание: Все целые числа от 10 до 1 ");
        for (int i = 10; i > 0; i--) {
            System.out.println(i);
        }

        System.out.println("\n3е задание: Все четные числа от 0 до 17 ");
        for (int i = 0; i <= 17; i += 2) {
            System.out.println(i);
        }

        System.out.println("\n4е задание: Все числа от 10 до −10 от бо́льшего числа к меньшему ");
        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }

        System.out.println("\n5е задание: все високосные года, начиная с 1904 года до 2096 ");
        for (int i = 1904; i < 2096; i += 4) {
            System.out.println(i + " год является високосным");
        }

        System.out.println("\n6е задание: вывести в консоль последовательность чисел 7 14 21 28 35 42 49 56 63 70 77 84 91 98 ");
        for (int i = 7; i <= 98; i += 7) {
            System.out.print(i + " ");
        }

        System.out.println("\n7е задание: вывести в консоль последовательность чисел 1 2 4 8 16 32 64 128 256 512 ");
        for (int i = 1; i <= 512; i *= 2) {
            System.out.print(i + " ");
        }

        System.out.println("\n8е задание: вывести сумму накоплений за каждый месяц в консоль ");
        int savings = 29000;
        int total = 0;
        int monthNumber = 0;
        for (int index = 0; index < 12; index++) {
            total += savings;
            monthNumber++;
            System.out.println("Месяц " + monthNumber + ", сумма накоплений равна " + total + " рублей");
        }

        System.out.println("\n9е задание: вывести сумму накоплений за каждый месяц в консоль ");
        savings = 29000;
        total = 0;
        monthNumber = 0;
        int perYearPercentage = 12;
        for (int index = 0; index < 12; index++) {
            total += savings;
            monthNumber++;
            total += ((total / 100) * perYearPercentage) / 12;
            System.out.println("Месяц " + monthNumber + ", сумма накоплений равна " + total + " рублей");
        }

        System.out.println("\n10е задание: вывести таблицу умножения на 2 ");
        int firstMultiplier = 2;
        int lastMultiplier = 0;
        for (int index = 0; index < 10; index++) {
            lastMultiplier++;
            System.out.println(firstMultiplier + " * " + lastMultiplier + " = " + firstMultiplier * lastMultiplier);
        }
    }
}