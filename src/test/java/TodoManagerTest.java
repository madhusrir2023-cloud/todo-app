import org.junit.jupiter.api.Test; 
import org.junit.jupiter.api.BeforeEach; 
import static org.junit.jupiter.api.Assertions.*; 
 
public class TodoManagerTest { 
    private TodoManager todoManager; 
 
    @BeforeEach 
    void setUp() { 
        todoManager = new TodoManager(); 
    } 
 
    @Test 
    void testAddAndUpdate() { 
        todoManager.addTask("1", "Fix Consistency Bug"); 
        assertEquals("Fix Consistency Bug", todoManager.getTask("1")); 
         
        todoManager.updateTask("1", "Bug Fixed"); 
        assertEquals("Bug Fixed", todoManager.getTask("1")); 
    } 
 
    @Test 
    void testDelete() { 
        todoManager.addTask("2", "Temporary Task"); 
        assertTrue(todoManager.deleteTask("2")); 
        assertNull(todoManager.getTask("2")); 
    } 
} 
 
