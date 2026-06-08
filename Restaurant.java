import java.time.LocalTime;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicReference;

import static java.awt.SystemColor.menu;

public class Restaurant(){
    Scanner scannerStr=new Scanner(System.in);
    Scanner scannerNum=new Scanner(System.in);
    public void start(){
        while(menu) System.out.println("""
                1.Registration
                2.Login
                3.Again login
                4 exit
                """);
        int menu =scannerStr.nextInt();
        switch (menu){
            case 1-> Registration();
            case 2-> Login();
            case 3->Againlogin();
        }
    }
}

private void Registration(){
    Scanner scanner=new Scanner(System.in);
    System.out.println("enter name");String name=scanner.nextLine();
    System.out.println("enter password");String password=scanner.nextLine();
   String user=user.put(password,name);

}
 private void Login(){
    Scanner scanner=new Scanner(System.in);
     System.out.println("enter name  ");String name=scanner.nextLine();
     System.out.println("enter password ");String password =scanner.nextLine();
    String user=userMap.get(password);
    if(Objects.isNull(user)){
        System.out.println("password or name wrong");
        Againlogin();
    }else {
        System.out.println("successfully");
    }
 }
 private void Againlogin() {
    int num=0;
    if(num==1){
     LocalTime localTime= LocalTime.now();
    LocalTime localTime1=localTime.plusHours(1);
     System.out.println("you blocked");
     if(localTime.isAfter(localTime1));
 }
}