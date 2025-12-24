import java.util.ArrayList;

public class StudentManagement {
    public ArrayList<Student> studentList;
    public StudentManagement() {
        studentList = new ArrayList<>();
    }
    public void showAllStudents() {
        for(Student student : studentList) {
            System.out.println(student.getInfo());
        }
    }
    public void addStudent(Student student) {
        studentList.add(student);
    }
    public void updateStudent(Student student) {
        for(int i = 0;i < studentList.size();++i){
            if(studentList.get(i).getId().equals(student.getId())){
                studentList.set(i, student);
                System.out.println("Updated successfully");
                return;
            }
            System.out.println("Student not found");
        }
    }
    public void removeStudentById(String id) {
        for(int i = 0;i < studentList.size();++i){
            if(studentList.get(i).getId().equals(id)){
                studentList.remove(i);
                System.out.println("Removed successfully");
                return;
            }
            System.out.println("Student not found");
        }
    }
    public Student searchStudentById(String id){
        for(Student student : studentList){
            if(student.getId().equals(id)){
                return student;
            }
        }
        return null;
    }

}
