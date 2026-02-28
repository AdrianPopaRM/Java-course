package teme.w12_jdbc.ex1_hello_user;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Optional;

public class HelloUserWithDB {
    public static void main(String[] args) throws SQLException, IOException {
        UserDAO.createUserTableIfMissing();

        Optional<UserDTO> user = UserDAO.getUser();

        if (user.isPresent()) {
            System.out.println("Hello " + user.get().getName() +
                    ", nice to see you again! Haven't seen you since " + user.get().getLoginTime());
            user.get().setLoginTime(LocalDateTime.now());
            UserDAO.update(user.get());
        } else {
            System.out.println("Hello stranger. Please enter your name:");
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            String nameUser = reader.readLine();
            UserDTO newUser = new UserDTO(nameUser, LocalDateTime.now());
            UserDAO.save(newUser);
        }
    }
}
