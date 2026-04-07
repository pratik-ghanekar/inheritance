package inheritance;

class Company {
    public Company() {
        System.out.println("Company Details");
    }
}

class Manager extends Company {
    public Manager() {
        System.out.println("Manager Info");
    }
}

class maiin6 {
    public static void main(String[] args) {
        new Manager();
    }
}