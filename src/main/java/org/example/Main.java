package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Scanner — это класс для чтения ввода с консоли. Мы создаём объект scanner, чтобы считывать данные, введённые пользователем в консоли.
        //System.in — это поток ввода, который представляет стандартный ввод (клавиатуру). Мы передаём его в конструктор Scanner, чтобы читать с клавиатуры.
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Выберите операцию:");
            System.out.println("1 - рубли в доллары");
            System.out.println("2 - доллары в рубли");
            System.out.println("3 - рубли в евро");
            System.out.println("4 - евро в рубли");
            System.out.println("0 - выход");

            int cmd = scanner.nextInt();
            if (cmd == 0) break;

            System.out.print("Введите сумму: ");
            double sum = scanner.nextDouble();

            double result;
            if (cmd == 1) {
                result = Converter.rubToUsd(sum);
            } else if (cmd == 2) {
                result = Converter.usdToRub(sum);
            } else if (cmd==3) {
                result = Converter.rubToEur(sum);
            } else if (cmd==4) {
                result = Converter.eurToRub(sum);
            } else {
                System.out.println("Неизвестная команда");
                continue;
            }

            System.out.println("Результат: " + result);
        }
    }
}