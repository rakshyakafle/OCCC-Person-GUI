//Rakshya Kafle

import java.io.Serializable;
import java.util.GregorianCalendar;

public class OCCCDate implements Serializable {
    private int day, month, year;

    public OCCCDate(int m, int d, int y) throws OCCCDateException {
        GregorianCalendar cal = new GregorianCalendar(y, m - 1, d);
        cal.setLenient(false);
        try {
            cal.getTime(); // Triggers validation
            if (cal.get(GregorianCalendar.YEAR) != y || 
                cal.get(GregorianCalendar.MONTH) != m - 1 || 
                cal.get(GregorianCalendar.DAY_OF_MONTH) != d) {
                throw new OCCCDateException();
            }
        } catch (Exception e) {
            throw new OCCCDateException();
        }
        this.month = m;
        this.day = d;
        this.year = y;
    }

    @Override
    public String toString() {
        return month + "/" + day + "/" + year;
    }
}

// Exception class required for the "Invalid Date!" popup
class OCCCDateException extends Exception {
    public OCCCDateException() {
        super("Invalid Date!");
    }
}