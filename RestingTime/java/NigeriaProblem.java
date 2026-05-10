import java.util.Scanner;
public class NigeriaProblem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a State: ");
        String state = input.nextLine().trim().intern();

        if (state == "Benue" || state == "Fct" || state == "Kogi" || state == "Nasarawa" || state == "Niger" || state == "Pleteau") {
            System.out.println("The State belong to North Central");

        } else if (state == "Adamawa" || state == "Bauchi" || state == "Borno" || state == "Gombe" || state == "Taraba" || state == "Yobe") {
            System.out.println("This State belong to north east");

        } else if (state == "Kaduna" || state == "Katsina" || state == "Kano" || state == "Kebbi" || state == "Sokoto" || state == "Jigawa" || state == "Zamfara") {
            System.out.println("This State belong to north east");

        } else if (state == "Abia" || state == "Anambra" || state == "Ebonyi" || state == "Enugu" || state == "Imo") {
            System.out.println("This state belong to South East");

        } else if (state == "Akwa - Ibom" || state == "Bayelsa" || state == "Cross - River" || state == "Delta" || state == "Edo" || state == "Rivers") {
            System.out.println("This state belong to South South");

        } else if (state == "Ekiti" || state == "Lagos" || state == "Osun" || state == "Ondo" || state == "Ogun" || state == "Oyo") {
            System.out.println("This State belongs to the South West");
        }else{
            System.out.println("State not recognised, please check the spellings and try Again");
            }

        }
    }








