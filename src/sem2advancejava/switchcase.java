package sem2advancejava;
import java.util.Scanner;
public class switchcase {

    public static void main(String[] args) {
        int a = 5;    
        int b = 2;
        char ch = '-';
        int result = switch (ch) {
        case '+'->a+b;
        case '-'->a-b;
        case '*'->a*b;
        case '/'->a/b;
        default->-1;
        };
        System.out.println(result);
    
        //multiple case labels
        String day = "monday";
        int d=switch(day) {
        case "monday","friday","sunday"->6;
        case "tuesday"->7;
        case "wednesday"->9;
        case "thursday","saturday"->8;
        default->-1;
        };
        System.out.println(d);
        
        //next 
        String days = "tuesday";
        String s=switch(days) {
        case "saturday","sunday"->"weekend";
        case "monday","tuesday","wednesday","thursday","friday"->"weekday";
        default->"invalid";
        };
        System.out.println(s);
        
        // next
        int months = 5;
        String season = switch (months) {
        case 1,2,12->"Winter";
        case 3,4,5->"spring";
        case 6,7,8->"monsoon";
        case 9,10,11->"autumn";
        default -> "Invalid Month";
        };
        System.out.println(season);
        
        //next
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter signal color: ");
        String signal = sc.nextLine();

        String action = switch(signal) {
        case "red" ->{
        	System.out.println("red signal");
        	//yield "STOP";
        	yield signal + " For STOP";
        }
        case "yellow" ->{
        	System.out.println("yellow signal");
        	yield "Wait";
        }
        case "green"->{
        	System.out.println("green signal");
        	yield "GO";
        }
        default->{
        	yield"invalid";
        }
        };
        System.out.println(action);
        sc.close();
        
       //next
        
        int num=2;
        String output=switch(num) {
        case 1:{
        	yield "one";
        }
        case 2:{
        	yield "two";
        }
        default:{
        	yield "invalid";
        }
        };
        System.out.println(output);
   }
    
}