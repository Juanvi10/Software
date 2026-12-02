package Model;

public class Usuario {

    public static final char GESTOR = 'a';
    public static final char OPERADOR = 'o';

    private String loginName;
    private String password;
    private char type;

    public Usuario(String loginName, String password, char type) {
        this.loginName = loginName;
        this.password = password;
        this.type = type;
    }

    public String getLoginName() {
        return loginName;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public char getType() {
        return type;
    }

    public void setType(char type) {
        this.type = type;
    }
}