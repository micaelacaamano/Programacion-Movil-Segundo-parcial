package com.example.parcial2;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Comprobante extends AppCompatActivity {

    private TextView tvcomp02, tvcomp03, tvcomp04, tvcomp05;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comprobante);

        tvcomp02= findViewById(R.id.tvcomp02);
        tvcomp03= findViewById(R.id.tvcomp03);
        tvcomp04= findViewById(R.id.tvcomp04);
        tvcomp05= findViewById(R.id.tvcomp05);



        Bundle bundle = getIntent().getExtras();
        tvcomp02.setText("Nombre del Huesped: " + bundle.getString("nombre"));
        tvcomp03.setText("Correo electronico: " + bundle.getString("email"));
        tvcomp04.setText("Tipo de habitación: " + bundle.getString("tipohabi"));
        tvcomp05.setText("Total a pagar: $ " + bundle.getInt("total"));
    }

    public void regresar(View View){
        finish();
    }

}