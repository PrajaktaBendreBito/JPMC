import java.util.List;
import com.example.model.User;

public class AuthService extends BaseService {
 private List users;

public boolean authenticate(String username, String password) {
    if (users == null || users.isEmpty()) return false;
for (User user : users) {
      if (user.getName().equals(username) && user.getPassword().equals(password)) {
        return true;
      }
  }
  return false;
 }

 @Test
 void testAuth() {
 assertEquals(true, authenticate("admin", "pass123"));
 }
}