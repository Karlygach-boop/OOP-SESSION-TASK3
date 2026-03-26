//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //Scanner scan = new Scanner(System.in);
    Student student = new Student();
    student.name = "Tom";
    int [] grades = {4,5,5,4,5};
    student.grades = grades;
    System.out.println("Name: "+student.name+"\nSredniy bal: "+student.calculateAverage());



}
