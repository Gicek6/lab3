PROJEKT ANDROID STUDIO – LABORATORIUM 3: INTENCJE

Projekt jest przygotowany w Javie.

OTWARCIE:
1. Rozpakuj archiwum ZIP.
2. W Android Studio wybierz File > Open.
3. Wskaż folder IntencjeAndroid (ten, w którym znajduje się settings.gradle).
4. Poczekaj na synchronizację Gradle.
5. Uruchom aplikację na emulatorze lub telefonie.

WAŻNE PRZED ODDANIEM:
- Otwórz app/src/main/java/pl/edu/zse/intencje/SecondActivity.java.
- W metodzie onCreate zmień tekst "Twoje Imię i Nazwisko" na swoje imię i nazwisko.
- Uruchom aplikację i przetestuj wszystkie trzy przyciski.
- Przy pierwszym uruchomieniu GPS zaakceptuj prośbę o dostęp do lokalizacji i włącz lokalizację w urządzeniu.
- W emulatorze ustaw lokalizację w Extended Controls > Location.

ZAWARTOŚĆ:
- MainActivity: trzy setOnClickListener, jawne uruchomienie SecondActivity, implicit Intent ACTION_VIEW dla URL, jawne uruchomienie ThirdActivity.
- SecondActivity: imię i nazwisko oraz instrukcja powrotu.
- ThirdActivity: GPS, runtime permissions, LocationListener, START/STOP z naprzemiennym blokowaniem.
- AndroidManifest.xml: uprawnienia ACCESS_FINE_LOCATION i ACCESS_COARSE_LOCATION.

Uwaga: aplikacja nie zawiera zrzutów ekranu z emulatora ani sprawozdania PDF, ponieważ trzeba je wykonać po uruchomieniu programu na Twoim urządzeniu.
