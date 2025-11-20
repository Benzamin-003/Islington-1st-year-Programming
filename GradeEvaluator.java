
/**
 * Write a description of class OHH here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class GradeEvaluator
{
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         int marks=sc.nextInt();
         
         String result = (marks>=40) ? "Pass" : "Fail";
        System.out.println(result);
     }
}