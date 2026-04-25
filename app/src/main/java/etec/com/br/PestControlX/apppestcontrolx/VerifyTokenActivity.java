package etec.com.br.PestControlX.apppestcontrolx;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import etec.com.br.PestControlX.apppestcontrolx.api.*;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class VerifyTokenActivity extends AppCompatActivity {

    EditText inputToken;
    Button btnVerificar;
    String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verify_token);

        inputToken = findViewById(R.id.inputToken);
        btnVerificar = findViewById(R.id.btnVerificar);

        email = getIntent().getStringExtra("email");

        btnVerificar.setOnClickListener(v -> verificar());
    }

    private void verificar() {

        String codigo = inputToken.getText().toString().trim();

        if (codigo.isEmpty()) {
            Toast.makeText(this, "Digite o código", Toast.LENGTH_SHORT).show();
            return;
        }

        AuthService service = ApiClient.getClient().create(AuthService.class);

        VerifyRequest request = new VerifyRequest(email, codigo);

        service.verify(request).enqueue(new Callback<VerifyResponse>() {

            @Override
            public void onResponse(Call<VerifyResponse> call, Response<VerifyResponse> response) {

                if (response.isSuccessful() && response.body() != null) {

                    salvarToken(response.body().token);

                    Toast.makeText(VerifyTokenActivity.this,
                            "Autenticado!",
                            Toast.LENGTH_SHORT).show();

                    startActivity(new Intent(VerifyTokenActivity.this, MainActivity.class));
                    finish();

                } else {
                    Toast.makeText(VerifyTokenActivity.this,
                            "Código inválido",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<VerifyResponse> call, Throwable t) {
                Toast.makeText(VerifyTokenActivity.this,
                        "Erro conexão",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void salvarToken(String token) {
        SharedPreferences prefs = getSharedPreferences("APP", MODE_PRIVATE);
        prefs.edit().putString("TOKEN", token).apply();
    }
}