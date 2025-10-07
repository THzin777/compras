package br.ulbra.compras;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;

public class MainActivity extends Activity {

    CheckBox checkboxarroz, checkboxleite, checkboxcarne, checkboxfeijao, checkboxrefrigerante;
    Button botaototaldacompra;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        checkboxarroz = findViewById(R.id.checkboxarroz);
        checkboxleite = findViewById(R.id.checkboxleite);
        checkboxcarne = findViewById(R.id.checkboxcarne);
        checkboxfeijao = findViewById(R.id.checkboxfeijao);
        checkboxrefrigerante = findViewById(R.id.checkboxrefrigerante);
        botaototaldacompra = findViewById(R.id.botaototaldacompra);

        botaototaldacompra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double total = 0;

                if (checkboxarroz.isChecked()) total += 2.69;
                if (checkboxleite.isChecked()) total += 5.00;
                if (checkboxcarne.isChecked()) total += 10.00;
                if (checkboxfeijao.isChecked()) total += 2.30;
                if (checkboxrefrigerante.isChecked()) total += 2.00;

                AlertDialog.Builder dialogo = new AlertDialog.Builder(MainActivity.this);
                dialogo.setTitle("Aviso");
                dialogo.setMessage("Valor total da compra: R$ " + String.format("%.2f", total));
                dialogo.setNeutralButton("OK", null);
                dialogo.show();
            }
        });
    }
}