
package day1;

import java.util.Scanner;

//if else statement 

public class If_else {
	
        public static void main(String[] args) {
        	        	

Scanner s = new Scanner(System.in);
System.out.println("Hey Enter a your marks ");
int marks = s.nextInt();


if (marks >= 90 && marks <= 100) { 
	System.out.println("Grade: A+" );
}else if (marks >= 75 && marks <= 90 ) {
	System.out.println("Grade: A ");
}else if (marks>=60 && marks <= 75 ) {
	System.out.println("Grade: B+");
}else if (marks>= 33 && marks<= 60) {
	System.out.println("Grade: B");
} else if (marks>=0 && marks<= 33 ){
	System.out.println("Grade: fail");
} else {
	System.out.println("Entered wrong Marks");
}


 }
}
