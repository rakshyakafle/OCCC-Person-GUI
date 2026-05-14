//Rakshya Kafle

public class OCCCPerson extends RegisteredPerson {
    private String studentId;

    public OCCCPerson(String fn, String ln, OCCCDate dob, String regId, String studentId) {
        super(fn, ln, dob, regId);
        this.studentId = studentId;
    }

    @Override
    public String toString() {
        return "[OCCCPerson] " + getName() + " StID: " + studentId;
    }
}