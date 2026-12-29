interface Father {
    void showFather();
}

interface Mother {
    void showMother();
}

class Child implements Father, Mother {

    public void showFather() {
        System.out.println("Properties inherited from Father");
    }

    public void showMother() {
        System.out.println("Properties inherited from Mother");
    }

    void showChild() {
        System.out.println("Child inherits from both interfaces");
    }
}

public class MultipleInheritance {
    public static void main(String[] args) {
        Child c = new Child();

        c.showFather();
        c.showMother();
        c.showChild();
    }
}