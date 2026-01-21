package com.example.parcial2;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private RadioButton rb1, rb2, rb3;
    private EditText et1, et2, et3, et4, et5;
    private Button btn1;
    private ImageButton btnregistrar, btnbuscar, btnlimpiar, btncomprobante;

    private int precio;
    private int cantnoche;
    private String tipohabi;
    private int total;
    AdminSQL administrador = new AdminSQL(this, "reservas", null, 1 );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        et3 = findViewById(R.id.et3);
        et4 = findViewById(R.id.et4);
        et5 = findViewById(R.id.et5);

        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);
        rb3 = findViewById(R.id.rb3);

        btn1 = findViewById(R.id.btn1);

        btnregistrar = findViewById(R.id.btnregistrar);
        btnbuscar = findViewById(R.id.btnbuscar);
        btnlimpiar = findViewById(R.id.btnlimpiar);
        btncomprobante = findViewById(R.id.btncomprobante);

    }

    public void calcular (View V) {

        if (rb1.isChecked()){
            precio= 1500;
            tipohabi = "Economica";
        } else if (rb2.isChecked()) {
            precio= 3000;
            tipohabi = "Comoda";
        }else if (rb3.isChecked()) {
            precio= 6000;
            tipohabi = "De lujo";
        } else {
            Toast.makeText(MainActivity.this, "Seleccione una opción", Toast.LENGTH_SHORT).show();
            return;
        }

        String nochesreser = et4.getText().toString();
        if (nochesreser.isEmpty()) {
            Toast.makeText(this, "Ingresa la cantidad de noches", Toast.LENGTH_SHORT).show();
            return;
        }

        cantnoche = Integer.parseInt(nochesreser);
        total= cantnoche * precio;

        et5.setText(String.valueOf(total));

    }

    public void registrar (View V) {

        SQLiteDatabase admin = administrador.getWritableDatabase();

        String nombre = et1.getText().toString();
        String dni = et2.getText().toString();
        String email = et3.getText().toString();

        if (nombre.isEmpty() || dni.isEmpty() || email.isEmpty() || tipohabi == null || total == 0 || cantnoche == 0) {
            Toast.makeText(this, "Completar todos los campos antes de registrar", Toast.LENGTH_SHORT).show();
            return;
        }

        ContentValues valores = new ContentValues();

        valores.put("nombre", nombre);
        valores.put("dni", dni);
        valores.put("email", email);
        valores.put("habitacion", tipohabi);
        valores.put("noches", cantnoche);
        valores.put("total", total);

        admin.insert("clientes", null, valores);
        admin.close();

        et1.setText("");
        et2.setText("");
        et3.setText("");
        et4.setText("");
        et5.setText("");

        Toast.makeText(this, "Se registro con éxito.", Toast.LENGTH_SHORT).show();
    }

    public void buscar (View V){
        SQLiteDatabase admin = administrador.getReadableDatabase();

        String cod = et2.getText().toString();

        if (cod.isEmpty()) {
            Toast.makeText(this, "Ingresar DNI para buscar", Toast.LENGTH_SHORT).show();
            return;
        }

        Cursor fila = admin.rawQuery("SELECT nombre, email, habitacion, noches, total FROM clientes where dni="+ cod, null);

        if (fila.moveToFirst()) {
            et1.setText(fila.getString(0));
            et3.setText(fila.getString(1));
            tipohabi = fila.getString(2);
            cantnoche = fila.getInt(3);
            total = fila.getInt(4);

            et4.setText(String.valueOf(cantnoche));
            et5.setText(String.valueOf(total));

            if (tipohabi.equals("Economica")) {
                rb1.setChecked(true);
                } else if (tipohabi.equals("Comoda")) {
                    rb2.setChecked(true);
                    } else {
                        rb3.setChecked(true);
            }

        } else
            Toast.makeText(this, "No existe registro.", Toast.LENGTH_SHORT).show();

        admin.close();
    }

        public void limpiar (View V) {

            et1.setText("");
            et2.setText("");
            et3.setText("");
            et4.setText("");
            et5.setText("");
            rb1.setChecked(false);
            rb2.setChecked(false);
            rb3.setChecked(false);

            Toast.makeText(this, "Ingrese registro.", Toast.LENGTH_SHORT).show();
        }

    public void comprobante(View V) {

         Intent i= new Intent(this, Comprobante.class);

         String nombre = et1.getText().toString();
         String dni = et2.getText().toString();
         String email = et3.getText().toString();

         if (nombre.isEmpty() || dni.isEmpty() || email.isEmpty() || tipohabi == null || cantnoche == 0 || total == 0) {
            Toast.makeText(this, "Error al buscar los datos, intente nuevamente", Toast.LENGTH_SHORT).show();
            return;
         }

         i.putExtra("nombre", nombre);
         i.putExtra("dni", dni);
         i.putExtra("email", email);
         i.putExtra("tipohabi", tipohabi);
         i.putExtra("cantnoche", cantnoche);
         i.putExtra("total", total);

        startActivity(i);


    }
}
