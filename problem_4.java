import java.util.Scanner;
public class problem_4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int secret = 27;
        boolean found = false;
        for(int i=1;i<=5;i++){
            int guess = sc.nextInt();

            if(guess==secret){
                System.out.println("Congo! Correct");
                found = true;
                break;
            }
            else if(guess<secret){
                System.out.println("Too Low");
            }
            else{
                System.out.println("Too High");
            }
        }
        if(!found)
            System.out.println("Better luck next time");
    }
}
