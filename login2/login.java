import java.io.*;
import java.util.*;

public class login {
    private static final String USERS_FILE = "users.txt";
    private static final String REPORT_FILE = "report.txt";

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        
        System.out.println("...... QUIZ APP........");
            System.out.println("1. Signup");
                  System.out.println("2. Login");
                      System.out.print("Choose: ");
                              int choice = Integer.parseInt(sc.nextLine());

        String username = "";
        if (choice == 1) {
            signup(sc);
            System.out.print("Login now. Enter username: ");
            username = sc.nextLine().trim();
        } else if (choice == 2) {
            System.out.print("Enter username: ");
            username = sc.nextLine().trim();
        } else {
            System.out.println("Invalid choice!");
            sc.close();
            return;
        }

        System.out.println("Login successful! Starting quiz...");

    
                        String[][] questions = {
                             {"Capital of India?", "A) Delhi", "B) Mumbai", "C) Kolkata", "D) Chennai", "A"},
                                      {"2 + 2 = ?", "A) 3", "B) 4", "C) 5", "D) 6", "B"},
                                           {"Largest planet?", "A) Earth", "B) Jupiter", "C) Mars", "D) Venus", "B"},
                                                     {"Color of the sky?", "A) Blue", "B) Red", "C) Green", "D) Yellow", "A"},
                                                                    {"Sun rises from?", "A) West", "B) East", "C) North", "D) South", "B"}
                                                                                   };

                                            int correct = 0, wrong = 0;

        
        for (int i = 0; i < questions.length; i++) {
              System.out.println("\nQ" + (i+1) + ": " + questions[i][0]);
                        System.out.println(questions[i][1]);
                             System.out.println(questions[i][2]);
                                System.out.println(questions[i][3]);
                                        System.out.println(questions[i][4]);

                                       String answer = getAnswerWithTimer(sc, 10);

            if (answer == null) {
                System.out.println("Time up! No answer given.");
                wrong++;
            } else if (answer.equalsIgnoreCase(questions[i][5])) {
                System.out.println(" Correct!");
                correct++;
            } else {
                System.out.println(" Wrong! Correct: " + questions[i][5]);
                wrong++;
            }
        }

        int totalScore = correct;
System.out.println("\n.... QUIZ RESULT .......");
        System.out.println("Correct Answers: " + correct);
             System.out.println("Wrong Answers: " + wrong);
                   System.out.println("Total Score: " + totalScore + "/" + questions.length);

        
                         saveReport(username, totalScore);

    
                              showHighScore();

                                sc.close();
    }

    
    private static String getAnswerWithTimer(Scanner sc, int seconds) {
          Timer timer = new Timer();
                  final boolean[] timeUp = {false};

                      timer.schedule(new TimerTask() {
                           @Override
                              public void run() {
                                    timeUp[0] = true;
                                  System.out.println("\n Time is over!");
            }
        }, seconds * 1000);

        String input = null;
        try {
            long start = System.currentTimeMillis();
                                while ((System.currentTimeMillis() - start) < (seconds * 1000) && !sc.hasNextLine()) {} 
                                              if (sc.hasNextLine()) {
                                     input = sc.nextLine().trim().toUpperCase();
            }
        } catch (Exception e)
         {
             e.printStackTrace(); 
        }
                     finally { timer.cancel(); 
        }

                             return timeUp[0] ? null : input;
    }

    
    private static void signup(Scanner sc) throws IOException {
     System.out.print("Enter username: ");
         String u = sc.nextLine().trim();
             System.out.print("Enter password: ");
                 String p = sc.nextLine().trim();

  if (u.isEmpty() || p.isEmpty()) { System.out.println("Cannot be empty."); return; }

        try (FileWriter fw = new FileWriter(USERS_FILE, true)) {
            fw.write(u + "," + p + "\n");
        }
                      System.out.println("Signup successful!");
    }

    
    private static void saveReport(String username, int score) {
        try (FileWriter fw = new FileWriter(REPORT_FILE, true)) {
            fw.write(username + "," + score + "\n");
        } catch (IOException e) {
                      System.out.println("Error saving report: " + e.getMessage());
        }
    }

    private static void showHighScore() {
        File f = new File(REPORT_FILE);
        if (!f.exists()) {
                      System.out.println("No reports found.");
            return;
        }

        String topUser = " ";
        int topScore = -1;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                        String[] parts = line.split(",",2);
                                   int score = Integer.parseInt(parts[1]);
                if (score > topScore) {
                        topScore = score;
                                 topUser = parts[0];
                }
            }
        }
               catch (IOException e) { e.printStackTrace();
        }

                        System.out.println("\n HIGH SCORE");
                              System.out.println("User: " + topUser + "  Score: "+topScore );
        }
}
