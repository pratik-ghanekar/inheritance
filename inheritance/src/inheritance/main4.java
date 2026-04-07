package inheritance;

class University {
    public void Univers() {
        System.out.println("University System");
    }
}

class Student extends University {
    public void Stud() {
        System.out.println("Student Info");
    }
}

class Professor extends University {
    public void Prof() {
        System.out.println("Professor Info");
    }
}

class Staff extends University {
    public void Staf() {
        System.out.println("Staff Info");
    }
}

public class main4{
    public static void main(String[] args) {
        Student s1 =new Student();
        s1.Univers();
        s1.Stud();
    }
}    