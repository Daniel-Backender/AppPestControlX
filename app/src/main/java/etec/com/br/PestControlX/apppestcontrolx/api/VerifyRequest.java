package etec.com.br.PestControlX.apppestcontrolx.api;

public class VerifyRequest {

    public String email;
    public String codigo;

    public VerifyRequest(String email, String codigo) {
        this.email = email;
        this.codigo = codigo;
    }
}