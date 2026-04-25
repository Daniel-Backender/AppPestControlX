package etec.com.br.PestControlX.apppestcontrolx;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
public class UserTypeActivity extends AppCompatActivity {

    Button btnCliente, btnFuncionario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_type);

        btnCliente = findViewById(R.id.btnCliente);
        btnFuncionario = findViewById(R.id.btnFuncionario);

        btnCliente.setOnClickListener(v -> abrirLogin("CLIENTE"));
        btnFuncionario.setOnClickListener(v -> abrirLogin("FUNCIONARIO"));
    }

    private void abrirLogin(String tipo) {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.putExtra("tipo", tipo);
        startActivity(intent);
    }
}