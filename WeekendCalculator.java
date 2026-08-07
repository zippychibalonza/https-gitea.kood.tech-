package sprint;

import java.time.LocalDate;
import java.time.DayOfWeek;

public class WeekendCalculator {
    
    public long countWeekendDays(LocalDate startDate, LocalDate endDate) {
        long weekendCount = 0;
        LocalDate currentDate = startDate;
        
        while (!currentDate.isAfter(endDate)) {
            DayOfWeek dayOfWeek = currentDate.getDayOfWeek();
            if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
                weekendCount++;
            }
            currentDate = currentDate.plusDays(1);
        }
        
        return weekendCount;
    }
}