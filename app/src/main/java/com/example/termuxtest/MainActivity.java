package com.example.termuxtest;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView texto = new TextView(this);
        texto.setText("APK compilado pelo GitHub Actions!");
        texto.setTextSize(22);
        texto.setGravity(Gravity.CENTER);

        setContentView(texto);
    }
}
