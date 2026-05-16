// Gavin Wicker
// OCCC Spring 2026
// Advanced Java
// OCCC Date

import java.util.GregorianCalendar;
import java.util.Calendar;
import java.io.Serializable;

public class OCCCDate implements Serializable, Comparable<OCCCDate> {
    private int dayOfMonth;
    private int monthOfYear;
    private int year;
    private GregorianCalendar gc;

    private boolean dateFormat;
    private boolean dateStyle;
    private boolean dateDayName;

    public static final boolean FORMAT_US = true;
    public static final boolean FORMAT_EURO = false;

    public static final boolean STYLE_NUMBERS = true;
    public static final boolean STYLE_NAMES = false;

    public static final boolean SHOW_DAY_NAME = true;
    public static final boolean HIDE_DAY_NAME = false;

    public OCCCDate() {
        this.gc = new GregorianCalendar();

        this.dayOfMonth = this.gc.get(Calendar.DAY_OF_MONTH);
        this.monthOfYear = this.gc.get(Calendar.MONTH) + 1;
        this.year = this.gc.get(Calendar.YEAR);

        this.dateFormat = FORMAT_US;
        this.dateStyle = STYLE_NUMBERS;
        this.dateDayName = HIDE_DAY_NAME;
    }

    public OCCCDate(int day, int month, int year) {
        if (!isValidDate(day, month, year)) {
        	throw new InvalidOCCCDateException(
        			"Invalid OCCCDate: " + month + "/" + day + "/" + year);
        }
        
        this.gc= new GregorianCalendar(year, month -1, day);
        this.dayOfMonth = this.gc.get(Calendar.DAY_OF_MONTH);
        this.monthOfYear = this.gc.get(Calendar.MONTH) + 1;
        this.year = this.gc.get(Calendar.YEAR);
        
        this.dateFormat = FORMAT_US;
        this.dateStyle = STYLE_NUMBERS;
        this.dateDayName = HIDE_DAY_NAME;
    }

    public OCCCDate(GregorianCalendar gc) {
        this.gc = new GregorianCalendar(
            gc.get(Calendar.YEAR),
            gc.get(Calendar.MONTH),
            gc.get(Calendar.DAY_OF_MONTH)
        );

        this.dayOfMonth = this.gc.get(Calendar.DAY_OF_MONTH);
        this.monthOfYear = this.gc.get(Calendar.MONTH) + 1;
        this.year = this.gc.get(Calendar.YEAR);

        this.dateFormat = FORMAT_US;
        this.dateStyle = STYLE_NUMBERS;
        this.dateDayName = HIDE_DAY_NAME;
    }

    public OCCCDate(OCCCDate d) {
        this.gc = new GregorianCalendar(d.year, d.monthOfYear - 1, d.dayOfMonth);

        this.dayOfMonth = this.gc.get(Calendar.DAY_OF_MONTH);
        this.monthOfYear = this.gc.get(Calendar.MONTH) + 1;
        this.year = this.gc.get(Calendar.YEAR);

        this.dateFormat = d.dateFormat;
        this.dateStyle = d.dateStyle;
        this.dateDayName = d.dateDayName;
    }
    
    public OCCCDate(String date) {
    	String[] dissection = date.split("/");
    	this.monthOfYear = Integer.parseInt(dissection[0]);
    	this.dayOfMonth = Integer.parseInt(dissection[1]);
    	this.year = Integer.parseInt(dissection[2]);
    }

    public int getDayOfMonth() {
        return dayOfMonth;
    }

    public String getDayName() {
        String[] days = {
            "Sunday", "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday"
        };
        return days[gc.get(Calendar.DAY_OF_WEEK) - 1];
    }

    public int getMonthNumber() {
        return monthOfYear;
    }

    public String getMonthName() {
        String[] months = {
            "January", "February", "March", "April",
            "May", "June", "July", "August",
            "September", "October", "November", "December"
        };
        return months[monthOfYear - 1];
    }

    public int getYear() {
        return year;
    }

    public void setDateFormat(boolean df) {
        this.dateFormat = df;
    }

    public void setStyleFormat(boolean sf) {
        this.dateStyle = sf;
    }

    public void setDayName(boolean nf) {
        this.dateDayName = nf;
    }

    public int getDifferenceInYears() {
        OCCCDate today = new OCCCDate();
        return getDifferenceInYears(today);
    }

    public int getDifferenceInYears(OCCCDate d) {
        int diff = d.year - this.year;

        if (d.monthOfYear < this.monthOfYear ||
           (d.monthOfYear == this.monthOfYear && d.dayOfMonth < this.dayOfMonth)) {
            diff--;
        }

        return diff;
    }

    public boolean equals(OCCCDate dob) {
        if (dob == null) {
            return false;
        }

        return this.dayOfMonth == dob.dayOfMonth
            && this.monthOfYear == dob.monthOfYear
            && this.year == dob.year;
    }

    public String toString() {
        String result;

        if (dateStyle == STYLE_NUMBERS) {
            if (dateFormat == FORMAT_US) {
                result = String.format("%02d/%02d/%04d", monthOfYear, dayOfMonth, year);
            } else {
                result = String.format("%02d/%02d/%04d", dayOfMonth, monthOfYear, year);
            }
        } else {
            if (dateFormat == FORMAT_US) {
                result = String.format("%s %02d, %04d", getMonthName(), dayOfMonth, year);
            } else {
                result = String.format("%02d %s %04d", dayOfMonth, getMonthName(), year);
            }
        }

        if (dateDayName == SHOW_DAY_NAME) {
            result = getDayName() + ", " + result;
        }

        return result;
    }
    
    private boolean isValidDate(int day, int month, int year) {
    	GregorianCalendar test = new GregorianCalendar(year, month - 1, day);
    	int testDay = test.get(Calendar.DAY_OF_MONTH);
    	int testMonth = test.get(Calendar.MONTH) + 1;
    	int testYear = test.get(Calendar.YEAR);
    	
    	return day == testDay && month == testMonth && year == testYear;
    }
    
    @Override
    public int compareTo(OCCCDate next) {
    	if (this.getYear() != next.getYear()) {
    		return this.getYear() - next.getYear();
    	}
    	
    	if (this.getMonthNumber() != next.getMonthNumber()) {
    		return this.getMonthNumber() - next.getMonthNumber();
    	}
    	
    	return this.getDayOfMonth() - next.getDayOfMonth();
    }
}