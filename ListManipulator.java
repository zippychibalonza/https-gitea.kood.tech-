package sprint;

import java.util.List;

public class ListManipulator {

    public List<String> manipulateList(List<String> list) {
        
        if (list == null || list.isEmpty()) {
            return list; // Return the empty list as is
        }
        
        
        list.remove(list.size() - 1);
        
       
        String message = "The size of the list is " + list.size();
        list.set(list.size() - 1, message);
        
        
        list.add("last");
        
        
        list.set(0, "first");
        
        
        return list;
    }
}
