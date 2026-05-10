    import java.util.Scanner;

    public class StudentGrade{

    static Scanner input = new Scanner(System.in);
    static int numberOfStudents;
    static int numberOfSubjects;
    static int[][]scores;


    public static void collectScores(){

    System.out.print("How many students do you have? ");
    numberOfStudents = input.nextInt();


    System.out.print("How many subjects do they have to offer? ");
    numberOfSubjects = input.nextInt();

    scores = new int [numberOfStudents][numberOfSubjects];

    for(int student = 0; student < numberOfStudents; student++){
        for(int subject = 0 subject < numberOfSubjects; subject++){

            System.out.println("Entering score for student" + (student + 1));
            System.out.print("Enter score for subject" + (subject + 1) +": ");
            int score = input.nextInt();



        while(score < 0 || score > 100){
            System.out.println("Invalid! Score must be betwwen 0 and 100");
            System.out.print("Enter score again: ");
            score = input.nextInt();
        }
        scores[student][subject] = score;
        System.out.println("Saving >>>>>>>>>>>>>>>");
        System.out.println("Saved successfully!");

                   }
             }


        }


        public static void DisplayTable(){

        System.out.println("================================");

        System.out.printf("%- 12s", "STUDENT");

        for(int subject = 0; subject < numberOfSubjects; subject++){

        System.out.printf("%-8s", "SUB" + (subject + 1));

        System.out.printf("%-8s%-8s%-8s%n", "TOT", "AVE", "POS");

        System.out.println("=================================");

        for(int student = 0; student < numberOfStudents; subject++){
            total = total + scores[student][subject];
            }
        double average = (double) total / numberOfStudents;

        int position = calculatePosition(student, total);
        System.out.print("%-12s", "student" + (student + 1));

        for(int subject = 0 subject < numberOfSubjects; subject++){
            System.out.printf("%-8d", scores[student][subject]);
            }

        System.out.printf("%-8d%-8.2f%-8d%n", total, avearage, position);
            }

        System.out.println("===================================");


        }
    }














        

        



    }
