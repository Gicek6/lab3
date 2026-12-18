package pl.edu.zse.intencje;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class ThirdActivity extends Activity {

    private static final int KOD_UPRAWNIEN_LOKALIZACJI = 701;

    private Button btnStartGPS, btnStopGPS;
    private TextView wartoscSzerokosci, wartoscDlugosci;
    private LocationManager menedzerLokalizacji;
    private boolean oczekujeNaStart = false;

    private final LocationListener nasluchiwaczGPS = new LocationListener() {
        @Override
        public void onLocationChanged(Location lokalizacja) {
            wartoscSzerokosci.setText(String.valueOf(lokalizacja.getLatitude()));
            wartoscDlugosci.setText(String.valueOf(lokalizacja.getLongitude()));
        }

        @Override
        public void onStatusChanged(String provider, int status, Bundle extras) {

        }

        @Override
        public void onProviderEnabled(String provider) {
            Toast.makeText(ThirdActivity.this, "Dostawca lokalizacji jest dostępny.", Toast.LENGTH_SHORT).show();
        }

        @Override
        public void onProviderDisabled(String provider) {
            Toast.makeText(ThirdActivity.this, "Włącz lokalizację GPS w urządzeniu.", Toast.LENGTH_LONG).show();
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        btnStartGPS = findViewById(R.id.btnStartGPS);
        btnStopGPS = findViewById(R.id.btnStopGPS);
        wartoscSzerokosci = findViewById(R.id.wartoscSzerokosci);
        wartoscDlugosci = findViewById(R.id.wartoscDlugosci);

        menedzerLokalizacji = (LocationManager) getSystemService(LOCATION_SERVICE);

        btnStartGPS.setEnabled(true);
        btnStopGPS.setEnabled(false);

        btnStartGPS.setOnClickListener(v -> rozpocznijOdczyt());
        btnStopGPS.setOnClickListener(v -> zatrzymajOdczyt());
    }

    private boolean maUprawnieniaLokalizacji() {
        boolean dokladna = checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED;
        boolean przyblizona = checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION)
                == PackageManager.PERMISSION_GRANTED;
        return dokladna || przyblizona;
    }

    private void rozpocznijOdczyt() {
        if (!maUprawnieniaLokalizacji()) {
            oczekujeNaStart = true;
            requestPermissions(new String[]{
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
            }, KOD_UPRAWNIEN_LOKALIZACJI);
            return;
        }
        wlaczAktualizacjeLokalizacji();
    }

    private void wlaczAktualizacjeLokalizacji() {
        try {
            String dostawca = LocationManager.GPS_PROVIDER;
            if (!menedzerLokalizacji.isProviderEnabled(dostawca)) {
                Toast.makeText(this, "Włącz GPS lub lokalizację w ustawieniach urządzenia.", Toast.LENGTH_LONG).show();
                return;
            }

            menedzerLokalizacji.requestLocationUpdates(dostawca, 1000L, 0f, nasluchiwaczGPS);
            btnStartGPS.setEnabled(false);
            btnStopGPS.setEnabled(true);
            Toast.makeText(this, "Odczytywanie lokalizacji rozpoczęte.", Toast.LENGTH_SHORT).show();
        } catch (SecurityException exception) {
            Toast.makeText(this, "Brak uprawnień do lokalizacji.", Toast.LENGTH_LONG).show();
        }
    }

    private void zatrzymajOdczyt() {
        if (menedzerLokalizacji != null) {
            menedzerLokalizacji.removeUpdates(nasluchiwaczGPS);
        }
        btnStartGPS.setEnabled(true);
        btnStopGPS.setEnabled(false);
        Toast.makeText(this, "Odczytywanie lokalizacji zatrzymane.", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == KOD_UPRAWNIEN_LOKALIZACJI) {
            boolean przyznano = false;
            for (int wynik : grantResults) {
                if (wynik == PackageManager.PERMISSION_GRANTED) {
                    przyznano = true;
                    break;
                }
            }

            if (przyznano && oczekujeNaStart) {
                oczekujeNaStart = false;
                wlaczAktualizacjeLokalizacji();
            } else {
                oczekujeNaStart = false;
                Toast.makeText(this, "Nie przyznano uprawnienia do lokalizacji.", Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (menedzerLokalizacji != null) {
            menedzerLokalizacji.removeUpdates(nasluchiwaczGPS);
        }
        if (btnStartGPS != null) {
            btnStartGPS.setEnabled(true);
            btnStopGPS.setEnabled(false);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (menedzerLokalizacji != null) {
            menedzerLokalizacji.removeUpdates(nasluchiwaczGPS);
        }
    }
}
