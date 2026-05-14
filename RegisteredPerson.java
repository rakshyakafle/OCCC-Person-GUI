//Rakshya Kafle

public class RegisteredPerson extends Person {
    private String regId;

    public RegisteredPerson(String fn, String ln, OCCCDate dob, String regId) {
        super(fn, ln, dob);
        this.regId = regId;
    }

    @Override
    public String toString() {
        return "[RegPerson] " + getName() + " ID: " + regId;
    }
}