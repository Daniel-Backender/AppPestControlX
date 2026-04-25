package etec.com.br.PestControlX.apppestcontrolx.api;

public class LoginRequest {

    public String email;
    public String senha;
    public String tipo;

    public LoginRequest(String email, String senha, String tipo) {
        this.email = email;
        this.senha = senha;
        this.tipo = tipo;
    }
}