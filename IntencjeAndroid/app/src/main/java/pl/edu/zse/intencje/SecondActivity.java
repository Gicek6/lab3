package pl.edu.zse.intencje;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class SecondActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tekstImieniaNazwiska = findViewById(R.id.tekstImieniaNazwiska);
        TextView tekstPowrotu = findViewById(R.id.tekstPowrotu);


        tekstImieniaNazwiska.setText("Gracjan Świtała");
        tekstPowrotu.setText("Kliknij przycisk Back, by wrócić do poprzedniego ekranu.");
    }
}
