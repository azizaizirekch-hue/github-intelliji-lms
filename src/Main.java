 import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static ArrayList<Group> groups = new ArrayList<>();
    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Lesson> lessons = new ArrayList<>();

    static String adminEmail = "peakca@gmail.com";
    static String adminPassword = "1235";

    static int groupId = 1;
    static int studentId = 1;
    static int lessonId = 1;

    public static void main(String[] args) {

        while (true) {

            System.out.println();
            System.out.println("****** God eveing! 🌆 Кутман кеч! *******");
            System.out.println("========]]======= LMS ===========");
            System.out.println("1. SIGN IN          - Киру");
            System.out.println("2. CHANGE PASSWORD  - Сырсоздү озгорту");
            System.out.println("0. EXIT             - чыгуу");
            System.out.println("=================");

            System.out.print("Command (буйрук): ");
            String command = scanner.nextLine();

            switch (command) {

                case "1":
                    signIn();
                    break;


                case "0":
                    System.out.println("Системадан чыктыңыз.");
                    return;

                default:
                    System.out.println("❌ Туура эмес буйрук!");
            }
        }
    }


    static void signIn() {

        System.out.print("Login (Email): ");
        String email = scanner.nextLine();

        if (!email.contains("@gmail.com")) {
            System.out.println("❌ Email тура эмес!");
            return;
        }

        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (email.equals(adminEmail) &&
                password.equals(adminPassword)) {

            System.out.println("✅ Ийгиликтуу кирдиниз!!");

            adminMenu();

        } else {

            System.out.println("Email же сырсоз тура эмес!");
        }
    }

    static void Password() {

        System.out.print("Email: ");
        String email = scanner.nextLine();

        if (!email.equals(adminEmail)) {
            System.out.println("❌ Email туура эмес!");
            return;
        }

        System.out.print("Old password: ");
        String oldPassword = scanner.nextLine();

        if (!oldPassword.equals(adminPassword)) {
            System.out.println("❌ Эски сырсоз туура эмес!");
            return;
        }

    }

    static void adminMenu() {

        while (true) {

            System.out.println();
            System.out.println("============ ADMIN MENU ==============");

            System.out.println("--- GROUP ---");
            System.out.println("1. ADD GROUP             - Група кошуу");
            System.out.println("2. GET GROUP BY NAME     - Группанын атын табу");
            System.out.println("3. UPDATE GROUP          - Группанын атын озгортуу");
            System.out.println("4. GET ALL GROUPS        - Бардык группалар");
            System.out.println("5. DELETE GROUP BY NAME  - Группаны Очуруу");

            System.out.println();
            System.out.println("--- STUDENT ---");
            System.out.println("6. ADD STUDENT TO GROUP  - Группага студент кошуу");
            System.out.println("7. UPDATE STUDENT        - Студентти озготуу");
            System.out.println("8. FIND STUDENT BY NAME  - Студентти аты менен табуу");
            System.out.println("9. GET STUDENTS BY GROUP - Группа боюнча студенттер");
            System.out.println("10. GET STUDENTS BY LESSON - Сабак боюнча студенттер");
            System.out.println("11. DELETE STUDENT BY EMAIL - Студентти очуру");

            System.out.println();
            System.out.println("--- LESSON ---");
            System.out.println("12. ADD LESSON TO GROUP  - Группага сабак кошуу");
            System.out.println("13. GET LESSON BY NAME    - Сабактын атын табуу");
            System.out.println("14. GET LESSONS BY GROUP  - Группа боюнча сабактар");
            System.out.println("15. DELETE LESSON BY ID   - Сабакты ID менен очуру");

            System.out.println();
            System.out.println("0. LOG OUT - Системадан чыгуу");

            System.out.println("===========================");

            System.out.print("Command (буйрук): ");
            String command = scanner.nextLine();

            switch (command) {

                case "1":
                    getGroupByName();
                    break;

                case "2":
                    updateGroup();
                    break;

                case "3":
                    getAllGroups();
                    break;

                case "4":
                    deleteGroupByName();
                    break;

                case "5":
                    addStudentToGroup();
                    break;

                case "6":
                    updateStudent();
                    break;

                case "7":
                    findStudentByName();
                    break;

                case "9":
                    getStudentsByGroup();
                    break;

                case "10":
                    getStudentsByLesson();
                    break;

                case "11":
                    deleteStudentByEmail();
                    break;

                case "12":
                    addLessonToGroup();
                    break;

                case "13":
                    getLessonByName();
                    break;

                case "14":
                    getLessonsByGroup();
                    break;

                case "15":
                    deleteLessonById();
                    break;

                case "0":
                    System.out.println("Системадан чыктыңыз.");
                    return;

                default:
                    System.out.println("❌ Туура эмес буйрук!");
            }
        }
    }

    static void getGroupByName() {

        System.out.print("Group name: ");
        String name = scanner.nextLine();

        Group group = findGroup(name);

        if (group == null) {

            System.out.println("❌ Группа табылган жок!");

        } else {

            System.out.println(group);
        }
    }

    static void updateGroup() {

        System.out.print("Old group name: ");
        String oldName = scanner.nextLine();

        Group group = findGroup(oldName);

        if (group == null) {

            System.out.println("❌ Группа табылган жок!");
            return;
        }

        System.out.print("New group name: ");
        String newName = scanner.nextLine();

        group.name = newName;
 System.out.println("✅ Группа өзгөртүлдү!");
    }

    static void getAllGroups() {

        if (groups.isEmpty()) {

            System.out.println("❌ Группа жок!");
            return;
        }

        System.out.println("----- ALL GROUPS -----");

        for (Group group : groups) {

            System.out.println(group);
        }
    }

    static void deleteGroupByName() {

        System.out.print("Group name: ");
        String name = scanner.nextLine();

        Group group = findGroup(name);

        if (group == null) {

            System.out.println("❌ Группа табылган жок!");
            return;
        }

        groups.remove(group);

        students.removeIf(student ->
                student.groupName.equalsIgnoreCase(name));

        lessons.removeIf(lesson ->
                lesson.groupName.equalsIgnoreCase(name));

        System.out.println("✅ Группа өчүрүлдү!");
    }

    static Group findGroup(String name) {

        for (Group group : groups) {

            if (group.name.equalsIgnoreCase(name)) {

                return group;
            }
        }

        return null;
    }

    static void addStudentToGroup() {

        System.out.print("Student name: ");
        String name = scanner.nextLine();

        System.out.print("Student email: ");
        String email = scanner.nextLine();

        System.out.print("Group name: ");
        String groupName = scanner.nextLine();

        if (findGroup(groupName) == null) {

            System.out.println("❌ Мындай группа жок!");
            return;
        }

        Student student =
                new Student(studentId, name, email, groupName);

        students.add(student);

        studentId++;

        System.out.println("✅ Студент групага кошулду!");
    }

    static void updateStudent() {

        System.out.print("Student email: ");
        String email = scanner.nextLine();

        Student student = findStudentByEmail(email);

        if (student == null) {

            System.out.println("❌ Студент табылган жок!");
            return;
        }

        System.out.print("New name: ");
        String newName = scanner.nextLine();

        System.out.print("New group name: ");
        String newGroup = scanner.nextLine();

        if (findGroup(newGroup) == null) {

            System.out.println("❌ Мындай группа жок!");
            return;
        }

        student.name = newName;
        student.groupName = newGroup;

        System.out.println("✅ Студент өзгөртүлдү!");
    }

    static void findStudentByName() {

        System.out.print("Student name: ");
        String name = scanner.nextLine();

        boolean found = false;

        for (Student student : students) {

            if (student.name.equalsIgnoreCase(name)) {

                System.out.println(student);

                found = true;
            }
        }

        if (!found) {

            System.out.println("❌ Студент табылган жок!");
        }
    }

    static void getStudentsByGroup() {

        System.out.print("Group name: ");
        String groupName = scanner.nextLine();

        boolean found = false;

        for (Student student : students) {

            if (student.groupName.equalsIgnoreCase(groupName)) {

                System.out.println(student);

                found = true;
            }
        }

        if (!found) {

            System.out.println("❌ Бул группада студент жок!");
        }
    }

    static void getStudentsByLesson() {

        System.out.print("Lesson name: ");
        String lessonName = scanner.nextLine();

        Lesson lesson = findLesson(lessonName);

        if (lesson == null) {

            System.out.println("❌ Сабак табылган жок!");
            return;
        }

        System.out.println("----- STUDENTS -----");

        getStudentsByGroupName(lesson.groupName);
 }

    static void getStudentsByGroupName(String groupName) {

        boolean found = false;

        for (Student student : students) {

            if (student.groupName.equalsIgnoreCase(groupName)) {

                System.out.println(student);

                found = true;
            }
        }

        if (!found) {

            System.out.println("Студент жок.");
        }
    }

    static void deleteStudentByEmail() {

        System.out.print("Student email: ");
        String email = scanner.nextLine();

        Student student = findStudentByEmail(email);

        if (student == null) {

            System.out.println("❌ Студент табылган жок!");
            return;
        }

        students.remove(student);

        System.out.println("✅ Студент өчүрүлдү!");
    }

    static Student findStudentByEmail(String email) {

        for (Student student : students) {

            if (student.email.equalsIgnoreCase(email)) {

                return student;
            }
        }

        return null;
    }


    static void addLessonToGroup() {

        System.out.print("Lesson name: ");
        String name = scanner.nextLine();

        System.out.print("Group name: ");
        String groupName = scanner.nextLine();

        if (findGroup(groupName) == null) {

            System.out.println("❌ Мындай группа жок!");
            return;
        }

        Lesson lesson =
                new Lesson(lessonId, name, groupName);

        lessons.add(lesson);

        lessonId++;

        System.out.println("✅ Сабак группага кошулду!");
    }

    static void getLessonByName() {

        System.out.print("Lesson name: ");
        String name = scanner.nextLine();

        Lesson lesson = findLesson(name);

        if (lesson == null) {

            System.out.println("❌ Сабак табылган жок!");

        } else {

            System.out.println(lesson);
        }
    }

    static void getLessonsByGroup() {

        System.out.print("Group name: ");
        String groupName = scanner.nextLine();

        boolean found = false;

        for (Lesson lesson : lessons) {

            if (lesson.groupName.equalsIgnoreCase(groupName)) {

                System.out.println(lesson);

                found = true;
            }
        }

        if (!found) {

            System.out.println("Бул группада сабак жок!");
        }
    }

    static void deleteLessonById() {

        System.out.print("Lesson ID: ");

        int id;

        try {

            id = Integer.parseInt(scanner.nextLine());

        } catch (Exception e) {

            System.out.println("❌ ID сан болушу керек!");
            return;
        }

        Lesson foundLesson = null;

        for (Lesson lesson : lessons) {

            if (lesson.id == id) {

                foundLesson = lesson;
                break;
            }
        }

        if (foundLesson == null) {

            System.out.println("❌ Сабак табылган жок!");
            return;
        }

        lessons.remove(foundLesson);

        System.out.println("✅ Сабак очурулду!");
    }

    static Lesson findLesson(String name) {

        for (Lesson lesson : lessons) {

            if (lesson.name.equalsIgnoreCase(name)) {

                return lesson;
            }
        }

        return null;
    }

    static class Group {

        int id;
        String name;

        Group(int id, String name) {

            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {

            return "Group {" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    '}';
        }
    }


    static class Student {

        int id;
        String name;
        String email;
        String groupName;

        Student(int id,
                String name,
                String email,
                String groupName) {

            this.id = id;
            this.name = name;
            this.email = email;
            this.groupName = groupName;
        }

        @Override
        public String toString() {

            return "Student {" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", email='" + email + '\'' +
                    ", group='" + groupName + '\'' +
                    '}';
        }
    }


    static class Lesson {

        int id;
        String name;
        String groupName;

        Lesson(int id,
               String name,
               String groupName) {

            this.id = id;
            this.name = name;
            this.groupName = groupName;
        }

        @Override
        public String toString() {

            return "Lesson {" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", group='" + groupName + '\'' +
                    '}';
        }
    }
}




    static Scanner scanner = new Scanner(System.in);

    static String adminEmail = "admin@gmail.com";
    static String adminPassword = "1234";


    static String[] groupNames = new String[100];
    static int[] groupIds = new int[100];

    static int groupCount = 0;
    static int nextGroupId = 1;

    static String[] studentNames = new String[100];
    static String[] studentEmails = new String[100];
    static String[] studentGroups = new String[100];
    static int[] studentIds = new int[100];

    static int studentCount = 0;
    static int nextStudentId = 1;

    static String[] lessonNames = new String[100];
    static String[] lessonGroups = new String[100];
    static int[] lessonIds = new int[100];

    static int lessonCount = 0;
    static int nextLessonId = 1;



 static void deleteLesson() {

        System.out.print("Lesson ID: ");

        int id;

        try {

            id = Integer.parseInt(scanner.nextLine());

        } catch (Exception e) {

            System.out.println("ID сан болушу керек!");

            return;
        }

        int index = -1;

        for (int i = 0; i < lessonCount; i++) {

            if (lessonIds[i] == id) {

                index = i;

                break;
            }
        }

        if (index == -1) {

            System.out.println("Сабак табылган жок!");

            return;
        }

        for (int i = index; i < lessonCount - 1; i++) {

            lessonNames[i] = lessonNames[i + 1];

            lessonGroups[i] = lessonGroups[i + 1];

            lessonIds[i] = lessonIds[i + 1];
        }

        lessonCount--;

        System.out.println("Сабак очурулду!");
    }

void main() {
}


