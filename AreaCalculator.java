package sprint;

public class AreaCalculator {
    
    // Calculate area of square
    public static double calculateArea(double side) {
        double area = side * side;
        return roundToTwoDecimals(area);
    }
    
    // Calculate area of rectangle
    public static double calculateArea(double length, double width) {
        double area = length * width;
        return roundToTwoDecimals(area);
    }
    
    // Calculate area of circle
    public static double calculateArea(double radius, boolean calculate) {
        if (!calculate) {
            return Double.NaN;
        }
        double area = Math.PI * radius * radius;
        return roundToTwoDecimals(area);
    }
    
    // Helper method to round to 2 decimal places
    private static double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}