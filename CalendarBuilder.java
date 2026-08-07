package sprint;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.Locale;

public class CalendarBuilder {
    
    public static String buildCalendar(String monthName, int year) {
        Month month = Month.valueOf(monthName.toUpperCase());
        LocalDate firstDay = LocalDate.of(year, month, 1);
        int daysInMonth = month.length(year % 4 == 0 && (year % 100 != 0 || year % 400 == 0));
        int firstDayOfWeek = firstDay.getDayOfWeek().getValue();
        
        StringBuilder calendar = new StringBuilder();
        
        String monthYear = month.getDisplayName(TextStyle.FULL, Locale.ENGLISH).toUpperCase() + " " + year;
        calendar.append(monthYear).append("\n");
        
        calendar.append("Mon Tue Wed Thu Fri Sat Sun\n");
        
        for (int i = 1; i < firstDayOfWeek; i++) {
            calendar.append("    ");
        }
        
        for (int day = 1; day <= daysInMonth; day++) {
            if (day < 10) {
                calendar.append("  ").append(day);
            } else {
                calendar.append(" ").append(day);
            }
            
            int currentDayOfWeek = (firstDayOfWeek + day - 2) % 7 + 1;
            
            if (currentDayOfWeek == 7 && day != daysInMonth) {
                calendar.append("\n");
            } else if (day != daysInMonth) {
                calendar.append(" ");
            }
        }
        
        return calendar.toString().trim();
    }
}