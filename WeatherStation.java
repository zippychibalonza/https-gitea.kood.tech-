package sprint;

import java.util.*;

public class WeatherStation {
    // Store state for all data points
    private Double airTemp;
    private Double airPressure;
    private Double precipitation;
    private Double windSpeed;
    private Double windDirection;
    private Double humidity;
    private Double dewPoint;
    private Double soilMoisture;
    private Double cloudCover;
    
    // Map to convert IDs to field setters
    private final Map<Integer, FieldSetter> updateMap;
    
    // Functional interface for updating fields
    @FunctionalInterface
    private interface FieldSetter {
        void set(Double value);
    }
    
    public WeatherStation() {
        // Initialize all fields to NULL (null)
        clearState();
        
        // Build the update mapping
        updateMap = new HashMap<>();
        updateMap.put(1, value -> this.airTemp = value);
        updateMap.put(2, value -> this.airPressure = value);
        updateMap.put(7, value -> this.precipitation = value);
        updateMap.put(11, value -> this.windSpeed = value);
        updateMap.put(12, value -> this.windDirection = value);
        updateMap.put(13, value -> this.humidity = value);
        updateMap.put(14, value -> this.dewPoint = value);
        updateMap.put(15, value -> this.soilMoisture = value);
        updateMap.put(22, value -> this.cloudCover = value);
    }
    
    public void updateState(String message) {
        if (message == null || message.isEmpty()) {
            return;
        }
        
        // Split by newline to handle batch updates
        String[] lines = message.split("\n");
        
        for (String line : lines) {
            if (line.trim().isEmpty()) {
                continue;
            }
            
            // Split by comma to get ID and value
            String[] parts = line.split(",");
            if (parts.length != 2) {
                continue;
            }
            
            try {
                int id = Integer.parseInt(parts[0].trim());
                
                // Check if this ID is still in use
                if (!updateMap.containsKey(id)) {
                    continue; // Ignore old/unused IDs
                }
                
                String valueStr = parts[1].trim();
                Double value;
                
                if (valueStr.equalsIgnoreCase("NULL")) {
                    value = null;
                } else {
                    value = Double.parseDouble(valueStr);
                }
                
                // Update the appropriate field
                updateMap.get(id).set(value);
                
            } catch (NumberFormatException e) {
                // Invalid input, skip this line
                continue;
            }
        }
    }
    
    public String getState() {
        StringBuilder result = new StringBuilder();
        
        // Order matters - must be in ID order
        result.append("airTemp:").append(formatValue(airTemp));
        result.append("\nairPressure:").append(formatValue(airPressure));
        result.append("\nprecipitation:").append(formatValue(precipitation));
        result.append("\nwindSpeed:").append(formatValue(windSpeed));
        result.append("\nwindDirection:").append(formatValue(windDirection));
        result.append("\nhumidity:").append(formatValue(humidity));
        result.append("\ndewPoint:").append(formatValue(dewPoint));
        result.append("\nsoilMoisture:").append(formatValue(soilMoisture));
        result.append("\ncloudCover:").append(formatValue(cloudCover));
        
        return result.toString();
    }
    
    private String formatValue(Double value) {
        if (value == null) {
            return "NULL";
        }
        
        // Check if it's a whole number
        if (value == Math.floor(value)) {
            return String.format("%.1f", value);
        }
        
        // For non-whole numbers, remove trailing zeros
        String formatted = Double.toString(value);
        if (formatted.contains(".")) {
            formatted = formatted.replaceAll("0*$", "").replaceAll("\\.$", "");
        }
        return formatted;
    }
    
    public void clearState() {
        airTemp = null;
        airPressure = null;
        precipitation = null;
        windSpeed = null;
        windDirection = null;
        humidity = null;
        dewPoint = null;
        soilMoisture = null;
        cloudCover = null;
    }
}
    }
    
    public void updateState(String message) {
        if (message == null || message.isEmpty()) {
            return;
        }
        
        // Split by newline to handle batch updates
        String[] lines = message.split("\n");
        
        for (String line : lines) {
            if (line.trim().isEmpty()) {
                continue;
            }
            
            // Split by comma to get ID and value
            String[] parts = line.split(",");
            if (parts.length != 2) {
                continue;
            }
            
            try {
                int id = Integer.parseInt(parts[0].trim());
                
                // Check if this ID is still in use
                if (!ID_TO_KEY.containsKey(id)) {
                    continue; // Ignore old/unused IDs
                }
                
                String valueStr = parts[1].trim();
                
                if (valueStr.equalsIgnoreCase("NULL")) {
                    state.put(id, null);
                } else {
                    double value = Double.parseDouble(valueStr);
                    state.put(id, value);
                }
            } catch (NumberFormatException e) {
                // Invalid input, skip this line
                continue;
            }
        }
    }
    
    public String getState() {
        StringBuilder result = new StringBuilder();
        int count = 0;
        
        for (Map.Entry<Integer, String> entry : ID_TO_KEY.entrySet()) {
            int id = entry.getKey();
            String key = entry.getValue();
            Double value = state.get(id);
            
            if (count > 0) {
                result.append("\n");
            }
            
            result.append(key).append(":");
            if (value == null) {
                result.append("NULL");
            } else {
                // Format as decimal without trailing zeros
                if (value == Math.floor(value)) {
                    result.append(String.format("%.1f", value));
                } else {
                    // Remove trailing zeros if they exist
                    String formatted = Double.toString(value);
                    if (formatted.contains(".")) {
                        formatted = formatted.replaceAll("0*$", "").replaceAll("\\.$", "");
                    }
                    result.append(formatted);
                }
            }
            count++;
        }
        
        return result.toString();
    }
    
    public void clearState() {
        for (Integer id : ID_TO_KEY.keySet()) {
            state.put(id, null);
        }
    }
}
  
   
    