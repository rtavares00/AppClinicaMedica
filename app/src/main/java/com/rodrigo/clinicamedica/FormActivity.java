package com.rodrigo.clinicamedica;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.view.View;
import android.os.Handler;
import android.os.Looper;

public class FormActivity extends AppCompatActivity {

    protected boolean validarNome(String nomeDigitado)
    {
        if (nomeDigitado.isEmpty()) {
            Toast.makeText(this, "É Necessário Informar o Nome", Toast.LENGTH_SHORT).show();
        }

        return nomeDigitado.isEmpty();
    }

    protected boolean validarData(String dataDigitada)
    {
        if (dataDigitada.isEmpty()) {
            Toast.makeText(this, "É Necessário Informar a Data para Consulta", Toast.LENGTH_SHORT).show();
        }

        return dataDigitada.isEmpty();
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        EditText etNome = findViewById(R.id.etNome);
        EditText etData = findViewById(R.id.etData);
        Button btnConfirmar = findViewById(R.id.btnConfirmar);

        btnConfirmar.setOnClickListener(v -> {
            String nomeDigitado = etNome.getText().toString();
            String dataDigitada = etData.getText().toString();
            String successMessage = "Agendamento realizado com sucesso!";

            if(this.validarNome(nomeDigitado) == false && this.validarData(dataDigitada) == false)
            {
                Toast.makeText(this,successMessage,Toast.LENGTH_LONG).show();
                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    finish();
                }, 10000);
            }

        });
    }
}