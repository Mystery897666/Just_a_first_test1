package practice;

public class Practice {
    public static void main(String[] args) {
        int sumSecondTask = 0;
        long thirdTask = 1;

        System.out.println("Напишите программу, которая выводит на экран числа от 1 до 10.");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\n");
        System.out.println("Напишите программу, которая находит сумму всех чисел от 1 до 100.");
        for (int i = 0; i <= 100; i++) {
            sumSecondTask = sumSecondTask + i;
        }
        System.out.println(sumSecondTask);
        System.out.println("\nНайдите факториал заданного числа.");
        for (long i = 1; i <= 10; i++) {
            thirdTask = thirdTask * i;
            System.out.print(thirdTask +" ");
        }
        System.out.println("\n");
        System.out.println("Напишите проверку, является ли заданное число простым.");
    }


}
