public class Main {
    public static void main(String[] args) {
        Department department = new Department();
        Student[] students = department.getStudents();
        int studentsCount = students.length;

        for (Student i : students) {
            for (Student j : students) {
                if(i.points < j.points)
                    i.rating += 1;
            }
        }

        for (int i = 1; i <= studentsCount; i++) {
            for (Student j : students) {
                if(j.rating == i){
                    System.out.println(j.rating + ": " + j.name + ", " + j.points + " баллов, за " + j.reason + ". " + department.Arina.subject + ", преподаватель " + department.Arina.teacherName);
                }
            }
        }
    }
}
