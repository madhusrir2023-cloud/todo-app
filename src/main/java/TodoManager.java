import java.util.concurrent.ConcurrentHashMap; 
import java.util.Map; 
import java.util.Optional; 
 
public class TodoManager { 
    // ConcurrentHashMap prevents data corruption during simultaneous access 
    private final Map<String, String> tasks = new ConcurrentHashMap<>(); 
 
    public String addTask(String id, String taskName) { 
        if (taskName == null || id == null) return null; 
        tasks.put(id, taskName); 
        return id; 
    } 
 
    public String getTask(String id) { 
        return tasks.get(id); 
    } 
 
    public boolean updateTask(String id, String newName) { 
        if (tasks.containsKey(id)) { 
            tasks.put(id, newName); 
            return true; 
        } 
        return false; 
    } 
 
    public boolean deleteTask(String id) { 
        return tasks.remove(id) != null; 
    } 
 
    public int getTaskCount() { 
        return tasks.size(); 
    } 
}