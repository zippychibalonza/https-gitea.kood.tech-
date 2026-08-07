package sprint;

import java.util.List;
import java.util.stream.Collectors;

public class EmailDomainExtractor {
    
    public List<String> extractDomains(List<String> emails) {
        if (emails == null) {
            return List.of();
        }
        
        return emails.stream()
                .filter(email -> isValidEmail(email))
                .map(email -> extractDomain(email))
                .map(domain -> domain.toLowerCase())
                .distinct()
                .collect(Collectors.toList());
    }
    
    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        
        int atIndex = email.indexOf('@');
        int lastAtIndex = email.lastIndexOf('@');
        
        // Check if there is exactly one @ symbol
        if (atIndex == -1 || atIndex != lastAtIndex) {
            return false;
        }
        
        // Check if there is something before the @
        if (atIndex == 0) {
            return false;
        }
        
        // Check if there is a domain following the @
        if (atIndex == email.length() - 1) {
            return false;
        }
        
        return true;
    }
    
    private String extractDomain(String email) {
        int atIndex = email.indexOf('@');
        return email.substring(atIndex + 1);
    }
}