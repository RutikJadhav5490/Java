import java.util.Scanner; 
public class Lab3 { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int day = sc.nextInt(); 
        switch (day) { 
            case 1: 
            case 2: 
                System.out.println("Team Alpha"); 
                break;
            case 3: 
            case 4: 
                System.out.println("Team Bravo"); 
                break; 
            case 5: 
            case 6: 
            case 7: 
                System.out.println("Team Charlie"); 
                break; 
            default: 
                System.out.println("Invalid day number"); 
        } 
        sc.close(); 
    } 
}