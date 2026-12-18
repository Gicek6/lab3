package pl.edu.zse.intencje;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {

    private Button btnOtworzDane, btnOtworzStrone, btnPokazGPS;
    private EditText poleAdresuWWW;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnOtworzDane = findViewById(R.id.btnOtworzDane);
        btnOtworzStrone = findViewById(R.id.btnOtworzStrone);
        btnPokazGPS = findViewById(R.id.btnPokazGPS);
        poleAdresuWWW = findViewById(R.id.poleAdresuWWW);

        btnOtworzDane.setOnClickListener(v -> {
            Intent zamiarJawny = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(zamiarJawny);
        });

        btnOtworzStrone.setOnClickListener(v -> otworzAdresWWW());

        btnPokazGPS.setOnClickListener(v -> {
            Intent zamiarLokalizacji = new Intent(MainActivity.this, ThirdActivity.class);
            startActivity(zamiarLokalizacji);
        });
    }

    private void otworzAdresWWW() {
        String adres = poleAdresuWWW.getText().toString().trim();

        if (adres.isEmpty()) {
            Toast.makeText(this, "Wpisz adres strony WWW.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!adres.matches("(?i)^https?://.*")) {
            adres = "https://" + adres;
        }

        Intent zamiarPrzegladarki = new Intent(Intent.ACTION_VIEW, Uri.parse(adres));
        try {
            startActivity(zamiarPrzegladarki);
        } catch (ActivityNotFoundException exception) {
            Toast.makeText(this, "Brak aplikacji obsługującej adres WWW.", Toast.LENGTH_LONG).show();
        }
    }
}
