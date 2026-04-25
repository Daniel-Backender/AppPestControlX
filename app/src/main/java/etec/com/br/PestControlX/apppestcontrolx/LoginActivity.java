package etec.com.br.PestControlX.apppestcontrolx;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import etec.com.br.PestControlX.apppestcontrolx.api.*;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    EditText email, senha;
    Button btnLogin, btnCadastrar;

    String tipo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.inputEmail);
        senha = findViewById(R.id.inputSenha);
        btnLogin = findViewById(R.id.btnLogin);
        btnCadastrar = findViewById(R.id.btnCadastrar);

        tipo = getIntent().getStringExtra("tipo");

        if (tipo == null) {
            Toast.makeText(this, "Erro de tipo", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        btnLogin.setOnClickListener(v -> fazerLogin());

        btnCadastrar.setOnClickListener(v -> {
            Intent intent = new Intent(this, RegisterStep1Activity.class);
            intent.putExtra("tipo", tipo);
            startActivity(intent);
        });
    }

    private void fazerLogin() {

        String emailStr = email.getText().toString().trim();
        String senhaStr = senha.getText().toString().trim();

        if (emailStr.isEmpty() || senhaStr.isEmpty()) {
            Toast.makeText(this, "Preencha tudo", Toast.LENGTH_SHORT).show();
            return;
        }

        AuthService service = ApiClient.getClient().create(AuthService.class);

        LoginRequest request = new LoginRequest(emailStr, senhaStr, tipo);

        service.login(request).enqueue(new Callback<LoginResponse>() {

            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {

                if (response.isSuccessful()) {

                    Intent intent = new Intent(LoginActivity.this, VerifyTokenActivity.class);
                    intent.putExtra("email", emailStr);
                    startActivity(intent);
                    finish();

                } else {
                    Toast.makeText(LoginActivity.this, "Login inválido", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Toast.makeText(LoginActivity.this, "Erro conexão", Toast.LENGTH_SHORT).show();
            }
        });
    }
}