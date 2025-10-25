package hackathon.skandalaris;
import java.util.Scanner;

public class InputsFromPrevious {
    public static String budget(double budget, String Id){
        if (budget < 100){
            return Id = Id + "a";
        }
        else if (budget < 400 && budget > 100){
            return Id = Id + "b";
        }
        else if (budget < 600 && budget > 400){
            return Id = Id + "c";
        }
        else if (budget > 600 && budget < 1000){
            return Id = Id + "d";
        }
        return Id = Id + "e";
    }
    public static void households(double [] array){
        int i = 0;
        householdsHelper(array, i);
    }
    public static void householdsHelper(double [] array, int i) {    
        Scanner scan = new Scanner(System.in);   
        if (i == array.length){
            return;
        }
        double sum = 0;
        int c = i + 1;
        System.out.println("How many adults live in house " + c + "?");
        int adult = scan.nextInt();
        System.out.println("How many children live in house " + c + "?");
        double children = scan.nextInt();            
        System.out.println("How many dogs does house " + c + " have?");
        double dog = scan.nextInt();
        sum = adult;
        children = children/10.0;
        dog = dog/100.0;
        sum = sum + children + dog;
        array[i] = sum;
        householdsHelper(array, i+1);
    }
    
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);
        String Id = "";
        System.out.println("How many households are in your community?");
        int houseNum = scan.nextInt();
        double [] houses = new double [houseNum];
        households(houses);
        System.out.println("What is your yearly budget to spend on events?");
        double budget = scan.nextDouble();
        System.out.println(budget(budget, Id));
    }
}


