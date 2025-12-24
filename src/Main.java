public class Main {
    public static void main(String[] args) {
       StudentManagement sm = new StudentManagement();
        
       Student s1 = new Student("SE201047", "Minhdzai", 20);
       Student s2 = new Student("SE201048", "Anhdzai", 21);
       sm.addStudent(s1);
       sm.addStudent(s2);
       sm.showAllStudents();
       sm.removeStudentById("SE201047");
       sm.showAllStudents();
       sm.updateStudent( new Student("SE201048", "AnhdzaiUpdated", 22));
       sm.showAllStudents();
    }
}