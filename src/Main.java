//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("№1");
        for (int i = 1; i <= 10; i=i+1) {
            System.out.println(i);
        }
        System.out.println();
        System.out.println("№2");

        for (int i = 10; i >= 1; i=i-1) {
            System.out.println(i);
        }
        { System.out.println();}
        System.out.println("№3");

        for (int i = 0; i <= 17; i=i+2) {
            System.out.println(i);
        }
        { System.out.println();}
        System.out.println("№4");


        for (int i = 10; i >= -10; i=i-1) {
            System.out.println(i);
        }
        { System.out.println();}
        System.out.println("№5");

        for (int i = 1904; i <= 2096; i=i+4) {
            System.out.println(i + "Год являеся високосным");
        }
        { System.out.println();}
        System.out.println("№6");

        for (int i = 7; i <= 98; i=i+7) {
            System.out.println(i );
        }
        { System.out.println();}
        System.out.println("№7");


        for (int i = 1; i <= 512; i=i*2) {
            System.out.println(i );
        }
        { System.out.println();}
        System.out.println("№8");

        for (int month = 1; month <= 12; month++){
        int deposit = 29000;
        double sum = 0;
        sum = sum + deposit*month;
            System.out.println("Месяц "+ month +" сумма накоплений равна "+ sum +" рублей");
        }
        { System.out.println();}
        System.out.println("№9");

        for (int month = 1; month <= 12; month++){
            int deposit = 29000;
            double sum = 0;
            sum = sum + (deposit*month)+ (deposit/100);
            System.out.println("Месяц "+ month +" сумма накоплений равна "+ sum +" рублей");
        }
        { System.out.println();}
        System.out.println("№10");

        int table = 2;
        for (int num = 1; num <=10; num=num+1){
            int n = num*2;
            System.out.println(table+" * " + num+" = "+n);
        }






    }
}