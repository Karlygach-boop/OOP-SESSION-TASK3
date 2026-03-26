import java.time.LocalDate;

public class Student {
    String name;
    int [] grades;


   public double calculateAverage () {
        int summa = 0;
        for (int i = 0; i<grades.length; i++) {
            summa +=grades[i];
        }
        return (double) summa/ grades.length;

    }
     public String printStudentInfo () {
         System.out.println("Name: "+this.name+"\n Sredniy bal: "+calculateAverage());
         return this.name+calculateAverage();

     }





}
