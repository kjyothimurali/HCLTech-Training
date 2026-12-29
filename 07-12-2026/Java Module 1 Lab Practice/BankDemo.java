class Bank {
    double getRateOfInterest() {
        return 0.0;
    }
}

class SBI extends Bank {
    @Override
    double getRateOfInterest() {
        return 6.5;
    }
}

class ICICI extends Bank {
    @Override
    double getRateOfInterest() {
        return 7.0;
    }
}

class HDFC extends Bank {
    @Override
    double getRateOfInterest() {
        return 7.5;
    }
}

public class BankDemo {
    public static void main(String[] args) {
        Bank bank;

        bank = new SBI();
        System.out.println("SBI Rate of Interest: "
                + bank.getRateOfInterest() + "%");

        bank = new ICICI();
        System.out.println("ICICI Rate of Interest: "
                + bank.getRateOfInterest() + "%");

        bank = new HDFC();
        System.out.println("HDFC Rate of Interest: "
                + bank.getRateOfInterest() + "%");
    }
}