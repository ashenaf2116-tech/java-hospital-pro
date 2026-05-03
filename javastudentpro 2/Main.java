
class Person {
    protected String name;
    protected int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void introduce() {
        System.out.println("I am " + name);
    }
}

class Patient extends Person {

    Patient(String name, int age) {
        super(name, age);
    }

    void introduce() {
        super.introduce();
        System.out.println("I am a patient");
    }
}

class Doctor extends Person {

    Doctor(String name, int age) {
        super(name, age);
    }

    void introduce() {
        System.out.println("I am a doctor");
    }
}

class EmergencyPatient extends Patient {

    EmergencyPatient(String name, int age) {
        super(name, age);
    }
}

final class HospitalHead extends Person {

    HospitalHead(String name, int age) {
        super(name, age);
    }

    final void announce() {
        System.out.println("Follow hospital rules");
    }
}

class Vehicle {
    static void type() {
        System.out.println("General Vehicle");
    }
}

class Ambulance extends Vehicle {
    static void type() {
        System.out.println("Ambulance");
    }
}

public class Main {
    public static void main(String[] args) {

        Patient p = new Patient("ashenafi", 21);
        p.introduce();

        Doctor d = new Doctor("dagm", 20);
        d.introduce();

        EmergencyPatient e = new EmergencyPatient("heln", 21);
        e.introduce();

        HospitalHead h = new HospitalHead("bereket", 50);
        h.announce();

        Vehicle.type();
        Ambulance.type();

        System.out.println("Java does not support multiple inheritance with classes");
    }
}