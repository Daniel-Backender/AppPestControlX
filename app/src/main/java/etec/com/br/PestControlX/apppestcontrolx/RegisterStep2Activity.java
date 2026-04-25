package etec.com.br.PestControlX.apppestcontrolx;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Map;

import etec.com.br.PestControlX.apppestcontrolx.api.*;
import retrofit2.*;

public class RegisterStep2Activity extends AppCompatActivity {

    EditText inputEmail, inputSenha;
    Button btnFinalizar;

    String nome, cep, numero, rua, bairro, tipo, cnpj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_step2);

        inputEmail = findViewById(R.id.inputEmail);
        inputSenha = findViewById(R.id.inputSenha);
        btnFinalizar = findViewById(R.id.btnFinalizar);

        nome = getIntent().getStringExtra("nome");
        cep = getIntent().getStringExtra("cep");
        numero = getIntent().getStringExtra("numero");
        rua = getIntent().getStringExtra("rua");
        bairro = getIntent().getStringExtra("bairro");
        tipo = getIntent().getStringExtra("tipo");
        cnpj = getIntent().getStringExtra("cnpj");

        btnFinalizar.setOnClickListener(v -> registrar());
    }

    private void registrar() {

        String emailStr = inputEmail.getText().toString().trim();
        String senhaStr = inputSenha.getText().toString().trim();

        if (emailStr.isEmpty() || senhaStr.isEmpty()) {
            Toast.makeText(this, "Preencha tudo", Toast.LENGTH_SHORT).show();
            return;
        }

        AuthService service = ApiClient.getClient().create(AuthService.class);

        RegisterRequest request = new RegisterRequest(
                nome, emailStr, senhaStr, cep, numero, rua, bairro, tipo
        );

        service.register(request).enqueue(new Callback<RegisterResponse>() {

            @Override
            public void onResponse(Call<RegisterResponse> call, Response<RegisterResponse> response) {

                if (response.isSuccessful()) {

                    Toast.makeText(RegisterStep2Activity.this,
                            "Cadastro OK",
                            Toast.LENGTH_SHORT).show();

                    fazerLoginAutomatico(emailStr, senhaStr);

                } else {
                    Toast.makeText(RegisterStep2Activity.this,
                            "Erro: " + response.code(),
                            Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<RegisterResponse> call, Throwable t) {
                Toast.makeText(RegisterStep2Activity.this,
                        "Erro conexão",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void fazerLoginAutomatico(String email, String senha) {

        AuthService service = ApiClient.getClient().create(AuthService.class);

        LoginRequest request = new LoginRequest(email, senha, tipo);

        service.login(request).enqueue(new Callback<LoginResponse>() {

            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {

                if (response.isSuccessful()) {

                    Intent intent = new Intent(RegisterStep2Activity.this, VerifyTokenActivity.class);
                    intent.putExtra("email", email);
                    startActivity(intent);
                    finish();

                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Toast.makeText(RegisterStep2Activity.this,
                        "Erro login auto",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}