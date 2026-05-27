package br.ulbra.appcompras;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    CheckBox checkArroz, checkLeite, checkCarne,
            checkFeijao;
    Button btnTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        checkArroz = (CheckBox) findViewById(R.id.checkArroz);
        checkLeite = (CheckBox) findViewById(R.id.checkLeite);
        checkCarne = (CheckBox) findViewById(R.id.checkCarne);
        checkFeijao = (CheckBox) findViewById(R.id.checkFeijao);
        Button btnTotal = (Button) findViewById(R.id.btnTotal);
        btnTotal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double total = 0;
                if (checkArroz.isChecked()) { total += 2.69; }
                if (checkLeite.isChecked()) { total += 5.00; }
                if (checkCarne.isChecked()) { total += 9.7; }
                if (checkFeijao.isChecked()) { total += 2.30; }

                AlertDialog.Builder dialogo = new AlertDialog.Builder(MainActivity.this);
                dialogo.setTitle("Aviso");
                dialogo.setMessage("Valor total da compra: R$ " +
                        String.format(java.util.Locale.GERMANY, "%.2f", total));
                dialogo.setNeutralButton("OK", null);
                dialogo.show();
            }
        });


    }
}