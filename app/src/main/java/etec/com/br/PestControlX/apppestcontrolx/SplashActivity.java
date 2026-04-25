package etec.com.br.PestControlX.apppestcontrolx;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // 1. Referência única dos componentes
        ImageView logo = findViewById(R.id.logoSplash);
        ProgressBar progressBar = findViewById(R.id.loadingSplash);

        // 2. Inicia a animação de ENTRADA (Efeito Mira/Foco)
        Animation animEntrada = AnimationUtils.loadAnimation(this, R.anim.splash_entrar);
        logo.startAnimation(animEntrada);

        // 3. EFEITO EXTRA: Tremidinha de impacto (1 segundo após iniciar)
        // Isso simula o "alvo atingido" ou o disparo do spray
        new Handler().postDelayed(() -> {
            logo.animate()
                    .translationX(10f)
                    .setDuration(50)
                    .withEndAction(() -> logo.animate().translationX(-10f).setDuration(50)
                            .withEndAction(() -> logo.animate().translationX(0).setDuration(50).start())
                            .start())
                    .start();
        }, 1000);

        // 4. Handler principal para trocar de tela
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, UserTypeActivity.class);
            startActivity(intent);

            // 5. Aplica a animação de SAÍDA (Efeito Explosão/Spray)
            // Entrada da próxima: Fade in padrão | Saída desta: Seu splash_sair
            overridePendingTransition(android.R.anim.fade_in, R.anim.splash_sair);

            finish();
        }, 3500); // 3.5 segundos para garantir que todos os efeitos apareçam
    }
}