import java.util.Scanner;

class LoginCheck {
    public static void main(String[] args) {
        String validUser = "Furina";
        String validPass = "Furina500";

        
        boolean isUserValid = false;
        boolean isPassValid = false;

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Username: ");
        String inputUser = sc.nextLine();

        System.out.print("Enter Password: ");
        String inputPass = sc.nextLine();

        
        if (inputUser.equals(validUser)) {
            isUserValid = true;
        }

        
        if (inputPass.equals(validPass)) {
            isPassValid = true;
        }

       
        if (isUserValid && isPassValid) {
            System.out.println("Login Successful!");
        } else if (!isUserValid && !isPassValid) {
            System.out.println("Login Failed: Both username and password are incorrect.");
        } else if (!isUserValid) {
            System.out.println("Login Failed: Invalid username.");
        } else {
            System.out.println("Login Failed: Invalid password.");
        }

      
    }
}