package teme.w12_jdbc.ex1_hello_user;

import java.time.LocalDateTime;

public class UserDTO {

    private String name;
    private LocalDateTime loginTime;

    public UserDTO(String name, LocalDateTime loginTime) {
        this.name = name;
        this.loginTime = loginTime;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(LocalDateTime loginTime) {
        this.loginTime = loginTime;
    }
}
