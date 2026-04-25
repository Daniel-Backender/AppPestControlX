package etec.com.br.PestControlX.apppestcontrolx.api;

public class RegisterRequest {

    public String nome;
    public String email;
    public String senha;
    public String cep;
    public String numero;
    public String rua;
    public String bairro;
    public String tipo;
    public String cnpj;

    public RegisterRequest(String nome, String email, String senha,
                           String cep, String numero, String rua, String bairro,
                           String tipo) {

        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.cep = cep;
        this.numero = numero;
        this.rua = rua;
        this.bairro = bairro;
        this.tipo = tipo;
        this.cnpj = cnpj;
    }
}