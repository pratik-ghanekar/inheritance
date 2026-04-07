package inheritance;

class Insurance {
    public Insurance() {
        System.out.println("Insurance Policy");
    }
}

class HealthInsurance extends Insurance {
    public HealthInsurance() {
        System.out.println("Health Insurance");
    }
}

class FamilyHealthPlan extends HealthInsurance {
    public FamilyHealthPlan() {
        System.out.println("Family Health Plan");
    }
}

public class main5 {
    public static void main(String[] args) {
        new FamilyHealthPlan();
    }
}