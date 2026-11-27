package com.example.videojocs;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private ContactesDB helper;
    private SQLiteDatabase db;
    private SimpleCursorAdapter adaptador;
    private EditText nom, telefon;
    private TextView estat;
    private long idSeleccionat = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        nom = findViewById(R.id.nom);
        telefon = findViewById(R.id.telefon);
        ListView llistaContactes =findViewById(R.id.listContactes);

        adaptador = new SimpleCursorAdapter(this,
                R.layout.contacte_detall,
                consultar(),
                new String[]{"nom", "telefon"},
                new int[]{R.id.nom, R.id.telefon},
                0);
        llistaContactes.setAdapter(adaptador);
        db = helper.getWritableDatabase();

        llistaContactes.setOnItemClickListener((parent, view, position, id) -> {
            TextView idContacte = findViewById(R.id.idContacte);
            Cursor cursor = (Cursor) parent.getItemAtPosition(position);
            idSeleccionat = id;
            nom.setText(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("nom")));
            telefon.setText(cursor.getString(cursor.getColumnIndexOrThrow("genere")));
            idContacte.setText("Contacte #" + id);

        });


    }

    private Cursor consultar() {
        return db.rawQuery("SELECT _id, nom, telefon FROM contactes ORDER BY _id", null);
    }
}