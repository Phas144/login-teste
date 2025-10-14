package usuario;


public class User {
    private int id;
    private String username;
    private String senha;

    public int getId() {
        return id;
    }

    public String getusername() {
        return username;
    }

    public String getSenha() {
        return senha;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setusername(String username) {
        this.username = username;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
