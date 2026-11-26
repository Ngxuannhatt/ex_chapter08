package murach.data;
import java.io.*;
import java.util.*;
import murach.business.User;
public class UserIO {
    public static synchronized void add(User user, String filepath) throws IOException {
        File file = new File(filepath);
        file.getParentFile().mkdirs();
        try (PrintWriter out = new PrintWriter(new FileWriter(file, true))) {
            out.println(user.getEmail() + "|" + user.getFirstName() + "|" + user.getLastName() +
                    "|" + user.getDateOfBirth());
        }
    }

    public static ArrayList<User> getUsers(String filepath) throws IOException {
        ArrayList<User> users = new ArrayList<>();
        File file = new File(filepath);
        if (!file.exists()) {
            return users;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line = in.readLine();
            while (line != null) {
                StringTokenizer t = new StringTokenizer(line, "|");
                if (t.countTokens() >= 4) {
                    String email = t.nextToken();
                    String firstName = t.nextToken();
                    String lastName = t.nextToken();
                    String dateOfBirth = t.nextToken();
                    users.add(new User(firstName, lastName, email, dateOfBirth));
                }
                line = in.readLine();
            }
        }
        return users;
    }
}
