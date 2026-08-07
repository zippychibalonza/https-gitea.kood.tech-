package sprint;

import java.util.*;

public class WeatherStation {
    // Map to store the current state of all data points
    private final Map<Integer, Double> state;
    
    // Map to convert IDs to their string keys
    private static final Map<Integer, String> ID_TO_KEY = new LinkedHashMap<>();
    
    static {
        ID_TO_KEY.put(1, "airTemp");
        ID_TO_KEY.put(2, "airPressure");
        ID_TO_KEY.put(7, "precipitation");
        ID_TO_KEY.put(11, "windSpeed");
        ID_TO_KEY.put(12, "windDirection");
        ID_TO_KEY.put(13, "humidity");
        ID_TO_KEY.put(14, "dewPoint");
        ID_TO_KEY.put(15, "soilMoisture");
        ID_TO_KEY.put(22, "cloudCover");
    }
    
    public WeatherStation() {
        state = new HashMap<>();
        // Initialize all data points to NULL (represented as null)
        for (Integer id : ID_TO_KEY.keySet()) {
            state.put(id, null);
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
  
   
    