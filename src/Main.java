public class Main {
    public static void main(String[] args) {
//        Passpord passpord = new Passpord();
//        passpord.id = 12345;
//        passpord.first_name = "kulmamatov";
//        passpord.last_name = "ermek";
//        passpord.birth = "1.01.1991";
//        passpord.gender = 'M';


        Student student1 = new Student();
        student1.name = "ernis";
        student1.age = 17;
        student1.gruna = "java";

        Student student2 = new Student();
        student2.name = "sultan";
        student2.age = 17;
        student2.gruna = "js";

        Student student3 = new Student();
        student3.name = "aiana";
        student3.age = 18;
        student3.gruna = "java";

        Student student4 = new Student();
        student4.name = "ermek";
        student4.age = 19;
        student4.gruna = "java";

        Student student5 = new Student();
        student5.name = "ainura";
        student5.age = 20;
        student5.gruna = "js";


       Student[] students = {student1,student2,student3,student4,student5};
       int Java = 0;
       int JS = 0;
       for (Student student : students){
           if (student.gruna.equals("java")){
               Java++;
           }
           else {
               JS++;
           }
       }
        System.out.println("Java : " + Java);
        System.out.println("JS : " + JS);








    }


}