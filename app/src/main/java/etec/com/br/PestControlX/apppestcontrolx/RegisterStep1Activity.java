package etec.com.br.PestControlX.apppestcontrolx;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

public class RegisterStep1Activity extends AppCompatActivity {

    EditText inputNome, inputCep, inputNumero, inputRua, inputBairro, inputCnpj;
    Button btnProximo;

    String tipo, cnpj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_step1);

        inputNome = findViewById(R.id.inputNome);
        inputCep = findViewById(R.id.inputCep);
        inputNumero = findViewById(R.id.inputNumero);
        inputRua = findViewById(R.id.inputRua);
        inputBairro = findViewById(R.id.inputBairro);
        inputCnpj = findViewById(R.id.inputCnpj);
        btnProximo = findViewById(R.id.btnProximo);

        tipo = getIntent().getStringExtra("tipo");
        cnpj = getIntent().getStringExtra("cnpj");

        if (tipo == null) tipo = "CLIENTE"; // evitar crash

        configurarCampos();

        inputCep.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int i, int i1, int i2) {}
            public void onTextChanged(CharSequence s, int i, int i1, int i2) {}

            public void afterTextChanged(Editable s) {
                if (s.length() == 8) buscarCep(s.toString());
            }
        });

        btnProximo.setOnClickListener(v -> irProximo());
    }

    private void configurarCampos() {


        if ("FUNCIONARIO".equals(tipo)) {
            inputNome.setHint("Nome do funcionário");
            inputCnpj.setVisibility(View.VISIBLE);
            inputCnpj.setHint("CNPJ da empresa vinculada");
        }

        else {
            inputNome.setHint("Nome completo");
            inputCnpj.setVisibility(View.GONE);
        }

        if (cnpj != null) {
            inputCnpj.setText(cnpj);
        }
    }

    private void irProximo() {

        String nome = inputNome.getText().toString().trim();
        String cep = inputCep.getText().toString().trim();
        String numero = inputNumero.getText().toString().trim();
        String rua = inputRua.getText().toString();
        String bairro = inputBairro.getText().toString();
        String cnpjFinal = inputCnpj.getText().toString().trim();

        if (nome.isEmpty() || cep.isEmpty() || numero.isEmpty()) {
            Toast.makeText(this, "Preencha tudo", Toast.LENGTH_SHORT).show();
            return;
        }

        // só validar CNPJ se for necessário
        if ("FUNCIONARIO".equals(tipo)) {
            if (cnpjFinal.isEmpty()) {
                Toast.makeText(this, "Digite o CNPJ", Toast.LENGTH_SHORT).show();
                return;
            }

            if (cnpjFinal.length() != 14) {
                Toast.makeText(this, "CNPJ inválido", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        Intent intent = new Intent(this, RegisterStep2Activity.class);

        intent.putExtra("nome", nome);
        intent.putExtra("cep", cep);
        intent.putExtra("numero", numero);
        intent.putExtra("rua", rua);
        intent.putExtra("bairro", bairro);
        intent.putExtra("tipo", tipo);
        intent.putExtra("cnpj", cnpjFinal);

        startActivity(intent);
    }

    private void buscarCep(String cep) {
        new Thread(() -> {
            try {
                String json = new java.util.Scanner(
                        new java.net.URL("https://viacep.com.br/ws/" + cep + "/json/").openStream()
                ).useDelimiter("\\A").next();

                JSONObject obj = new JSONObject(json);

                runOnUiThread(() -> {
                    inputRua.setText(obj.optString("logradouro"));
                    inputBairro.setText(obj.optString("bairro"));
                });

            } catch (Exception e) {
                runOnUiThread(() ->
                        Toast.makeText(this, "Erro CEP", Toast.LENGTH_SHORT).show()
                );
            }
        }).start();
    }
}