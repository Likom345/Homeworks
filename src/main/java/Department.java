public class Department {
    String date = "22.11.2025";

    Teacher Arina = new Teacher("Арина М.", "ИиП");
    Teacher Nikolay = new Teacher("Николай К.", "Матанализ");
    Teacher Alena = new Teacher("Алёна А.", "Русский язык");


    Student Rinat = new Student("Ринат", "11-503", 45, "пусть будет");
    Student Malik = new Student("Малик", "11-503", 96, "экзамен");
    Student Ilchan = new Student("Ильхан", "11-503", 93, "ДЗ");
    Student Insaf = new Student("Инсаф", "11-503", 56, "автомат");

    public Student[] getStudents(){
        return new Student[] {Rinat, Malik, Ilchan, Insaf};
    }

    public Teacher[] getTeachers(){
        return new Teacher[] {Arina, Alena, Nikolay};
    }
}
