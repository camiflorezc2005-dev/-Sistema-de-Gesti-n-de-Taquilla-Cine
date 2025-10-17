package model;

public class usuarioModel {
    private int userId;
    private String userLogin;
    private String userPassword;

    public usuarioModel(){}

    public usuarioModel(String userLogin, String userPassword){
        this.userLogin = userLogin;
        this.userPassword = userPassword;
    }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getUserLogin() { return userLogin; }
    public void setUserLogin(String userLogin) { this.userLogin = userLogin; }

    public String getUserPassword() { return userPassword; }
    public void setUserPassword(String userPassword) { this.userPassword = userPassword; }
}

