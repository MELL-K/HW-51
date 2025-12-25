//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");
        int age = 17;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + " то он совершеннолетний");
        }
        if (age < 18) {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }

        System.out.println("Задача 2");
        int temp = 5;
        if (temp < 5) {
            System.out.println("На улице " + temp + " градусов, нужно надеть шапку");
        } else {
            System.out.println("На улице " + temp + " градусов, можно идти без шапки");
        }

        System.out.println("Задача 3");
        int speed = 60;
        if (speed > 60) {
            System.out.println("Если скорость " + speed + ", то придется заплатить штраф.");
        } else {
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно.");
        }

        System.out.println("Задача 4");
        int agePerson = 90;
        if (agePerson > 2 && agePerson <= 6) {
            System.out.println("Если возраст человека равен " + agePerson + ", то ему нужно ходить в детский сад.");
        }
        if (agePerson > 6 && agePerson <= 17) {
            System.out.println("Если возраст человека равен " + agePerson + ", то ему нужно ходить в школу.");
        }
        if (agePerson >= 18 && agePerson <= 24) {
            System.out.println("Если возраст человека равен " + agePerson + ", то его место в университете.");
        }
        if (agePerson > 24) {
            System.out.println("Если возраст человека равен " + agePerson + ", то ему пора ходить на работу.");
        }

        System.out.println("Задача 5");
        int ageChild = 9;
        if (ageChild < 5) {
            System.out.println("Если возраст ребенка равен " + ageChild + ", то он не может кататься на аттракционе.");
        }
        if (ageChild >= 5 && ageChild < 14) {
            System.out.println("Если возраст ребенка равен " + ageChild + ", то он может кататься только в сопровождении взрослого. Если взрослого нет, то кататься нельзя.");
        }
        if (ageChild >= 14) {
            System.out.println("Если возраст ребенка равен " + ageChild + ", то он может кататься без сопровождения взрослого.");
        }

        System.out.println("Задача 6");
        int peopleInWagon = 61;
        int capacityWagon = 102;
        int placesSeating = 60;
        //int placesStanding = capacityWagon - placesSeating;
        if (peopleInWagon >= capacityWagon) {
            System.out.println("В вагоне мест нет");
        }
        if (peopleInWagon >= placesSeating && peopleInWagon < capacityWagon) {
            System.out.println("В вагоне остались только стоячие места");
        } else {
            System.out.println("В вагоне есть и сидячие и стоячие места");
        }

        System.out.println("Задача 7");
        int one = 5;
        int two = 7;
        int three = 6;
        if (one > two && one > three) {
            System.out.println("Число " + one + " самое большое.");
        }
        if (two > one && two > three) {
            System.out.println("Число " + two + " самое большое.");
        } else if (three > one && three > two) {
            System.out.println("Число " + three + " самое большое.");
        }
    }
}
