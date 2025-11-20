
/**
 * Write a description of class B here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class LiteralPractice {
    
    long bigNumber = 9876543210L;     
    float decimalValue = 12.75f;       
    char copyrightSymbol = '\u00A9';  

    public static void main(String[] args) {
        LiteralPractice obj = new LiteralPractice();
        System.out.println("Long value: " + obj.bigNumber);
        System.out.println("Float value: " + obj.decimalValue);
        System.out.println("Char value: " + obj.copyrightSymbol);
    }
}