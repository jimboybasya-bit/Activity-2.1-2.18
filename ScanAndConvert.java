import java.util.Scanner;

public class ScanAndConvert {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter grade for Java: ");
        String javaGrade = input.next();
        System.out.print("Enter grade for C++: ");
        String cppGrade = input.next();
        System.out.print("Enter grade for C#: ");
        String csGrade = input.next();
        
        double java = Double.parseDouble(javaGrade);
        double cpp = Double.parseDouble(cppGrade);
        double cs = Double.parseDouble(csGrade);
        
        double average = (java + cpp + cs) / 3;
        
        System.out.println("\nJava: " + java);
        System.out.println("C++: " + cpp);
        System.out.println("C#: " + cs);
        System.out.println("Total Average: " + average);
        
        input.close();
    }
}
