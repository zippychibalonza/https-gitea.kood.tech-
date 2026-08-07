package sprint;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

public class WeatherStation {

    // Single source of truth: ID -> key, in the order the state must be reported.
    // Add/remove a data point here only - nowhere else needs to change.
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

    private final Map<Integer, Double> state = new LinkedHashMap<>();

    public WeatherStation() {
        clearState();
    }

    /**
     * Applies a (possibly multi-line) CSV update message. Unknown/retired IDs
     * and malformed lines are silently ignored, per spec.
     */
    public void updateState(String message) {
        if (message == null || message.isEmpty()) {
            return;
        }

        for (String rawLine : message.split("\n")) {
            String line = rawLine.trim();
            if (line.isEmpty()) {
                continue;
            }

            int commaIndex = line.indexOf(',');
            if (commaIndex < 0) {
                continue;
            }

            String idPart = line.substring(0, commaIndex).trim();
            String valuePart = line.substring(commaIndex + 1).trim();

            int id;
            try {
                id = Integer.parseInt(idPart);
            } catch (NumberFormatException e) {
                continue; // not a valid ID, skip this line
            }

            // Ignore IDs which are no longer in use
            if (!ID_TO_KEY.containsKey(id)) {
                continue;
            }

            Double value;
            if (valuePart.equalsIgnoreCase("NULL")) {
                value = null;
            } else {
                try {
                    value = Double.parseDouble(valuePart);
                } catch (NumberFormatException e) {
                    continue; // not a valid float, skip this line
                }
            }

            state.put(id, value);
        }
    }

    /**
     * Returns the full known state, one "key:value" pair per line, ordered by ID.
     */
    public String getState() {
        StringBuilder result = new StringBuilder();
        boolean first = true;

        for (Map.Entry<Integer, String> entry : ID_TO_KEY.entrySet()) {
            if (!first) {
                result.append("\n");
            }
            first = false;

            result.append(entry.getValue()).append(":").append(formatValue(state.get(entry.getKey())));
        }

        return result.toString();
    }

    /**
     * Resets every known data point back to NULL.
     */
    public void clearState() {
        state.clear();
        for (Integer id : ID_TO_KEY.keySet()) {
            state.put(id, null);
        }
    }

    /**
     * Formats a value as a float string with no unnecessary trailing zeros,
     * but always at least one decimal place (e.g. 0.0, 15.5, 1008.0).
     * Uses BigDecimal.valueOf (not `new BigDecimal(double)`) so we format the
     * shortest decimal that round-trips the double, avoiding both binary
     * floating-point noise and regex-based string surgery.
     */
    private String formatValue(Double value) {
        if (value == null) {
            return "NULL";
        }

        BigDecimal bd = BigDecimal.valueOf(value);

        // stripTrailingZeros() on zero is unreliable across JDK versions, so
        // handle it explicitly.
        if (bd.compareTo(BigDecimal.ZERO) == 0) {
            return "0.0";
        }

        bd = bd.stripTrailingZeros();
        if (bd.scale() < 1) {
            bd = bd.setScale(1);
        }

        return bd.toPlainString();
    }
}
  
      
            
   
       

  
   
    