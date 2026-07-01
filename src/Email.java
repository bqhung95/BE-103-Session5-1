import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Email {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập email: ");
        String email = sc.nextLine();
        email = email.trim();
        String emailRegex = "[a-zA-Z0-9._]+@[a-z]+\\.[a-z]{2,6}";
        System.out.println(email);
        if (email.matches(emailRegex)) {
            System.out.println("Email hợp lệ");
        }else{
            System.out.println("Email không hợp lệ");
        }

    }
}