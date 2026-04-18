//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) {

        //task1
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;

        System.out.println("Task 1: " + dog + ", " + cat + ", " + paper + ".");

        //task2

        var dog2 = dog +4;
        var cat2 = cat + 4;
        var paper2 = paper + 4;

        System.out.println("Task 2: " + dog2 + ", " + cat2 + ", " + paper2 + ".");

        //task3
        var dog3 = dog2 - 3.5;
        var cat3 = cat2 - 1.6;
        var paper3 = paper2 - 7639;

        System.out.println("Task 3: " + dog3 + ", " + cat3 + ", " + paper3 + ".");

        //task4

        System.out.println("Task 4: ");

        var friend = 19;
        System.out.println(friend);

        var friend2 = friend + 2;
        System.out.println(friend2);

        var friend3 = friend2 / 7;
        System.out.println(friend3);

        //task 5

        System.out.println("Task 5:");

        var frog = 3.5;
        System.out.println(frog);

        var frog2 = frog * 10;
        System.out.println(frog2);

        var frog3 = frog2 / 3.5;
        System.out.println(frog3);

        //task6
        System.out.println("Task 6:");
        var theFirstBoxer = 78.2;

        var theSecondBoxer = 82.7;

        var totalWeight = theFirstBoxer + theSecondBoxer;
        System.out.println("Общая масса боксеров равна = " + totalWeight);

        var weightDiffence = theSecondBoxer - theFirstBoxer;
        System.out.println("Разница в массе боксеров равна = " + weightDiffence);

        //task7

        var hh = theSecondBoxer % theFirstBoxer;
        System.out.println("Task 7: " + hh);

        //task8

        //Решите задачу с помощью арифметических функций.
        var allWorkTime = 640;
        var normalWorkTime = 8;

        var companyEmployees = allWorkTime / normalWorkTime ;
        System.out.println("Всего работников в компании — " + companyEmployees + " человек");

        var currentEmployees = companyEmployees + 94;

        var currentWorkingHours = allWorkTime / currentEmployees;

        System.out.println("Если в компании работает " +companyEmployees + " человек, то всего " +currentEmployees +
                " часов работы может " +
                "быть поделено между сотрудниками");

        System.out.println("Чтобы было: " + currentWorkingHours);

    }
}

