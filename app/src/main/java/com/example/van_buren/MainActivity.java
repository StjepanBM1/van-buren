package com.example.van_buren;

import android.graphics.Color;
import android.os.Bundle;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.RadioButton;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // skupi sve gluposti iz designea
        EditText ime = findViewById(R.id.editTextText);
        EditText prezime = findViewById(R.id.editTextText2);

        Spinner spinner = findViewById(R.id.spinner);

        RadioButton spol = findViewById(R.id.radioButton);

        Button button = findViewById(R.id.button); // saznaj

        TextView pred_ispis = findViewById(R.id.textView);  // za ispis predvidanja

        // spremi def. boju
        int DEF_BOJA = pred_ispis.getCurrentTextColor();

        /* orignalna ideja da će se i slika mijenjat; maknuto
        ImageView slika = findViewById(R.id.imageView);
        */

        // ispuni spinner s danima (1 - 31)
        ArrayList<String> dani = new ArrayList<>(); // arraylist jer zelimo da je promjenjive velicine

        dani.add("odaberi dan rođenja");    // placeholder text

        for (int i = 1; i <= 31; i++) {
            dani.add(String.valueOf(i));
        }

        // array adapter jer moramo prominit u view elemente
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                dani
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinner.setAdapter(adapter);

        // stringovi za ispis na ekran (predvidanja)
        String[] predvidanja = {
            "Pozitivna sam u pozitivnost ove tvrdnje",
            "Unutar dvije-tri godine",
            "Iduće prijestupne, kada Merkur bude retrogradan",
            "Sad si me naša pitat (vrti opet)",
            "Ako Bog da",
            "Moguće da  da, moguće da ne",
            "Ako se potrefi",
            "Samo se ti nadaj",
            "Lud si ako misliš da oće",
            "Koga ti zafrkavaš?"
        };

        // dugme sanzaj (kad se pritisne sta tria napravit)
        button.setOnClickListener(v -> {

            // formula je u word docx.

            // za racunanje je potrebno prebacit u obicni string
            String string_ime = ime.getText().toString().trim();
            String string_prezime = prezime.getText().toString().trim();

            // provjeri unos
            if (string_ime.isEmpty() || string_prezime.isEmpty()) {
                pred_ispis.setTextColor(Color.RED);
                pred_ispis.setText("unesi sve podatke!");
                return;
            }

            // je li korisnik odabrao dan? ako je nista, ako nije, ispisi error
            if (spinner.getSelectedItem().toString().equals(dani.get(0).toString())) {
                pred_ispis.setTextColor(Color.RED);
                pred_ispis.setText("odaberi dan rođenja!");
                return;
            }

            // prvo slovo imena
            int PSI = string_ime.codePointAt(0);

            // dan rodenja
            int DR = Integer.parseInt(
                    spinner.getSelectedItem().toString()
            );

            // broj slova imena i prezimena
            int BSI = string_ime.codePointCount(0, string_ime.length());
            int BSP = string_prezime.codePointCount(0, string_prezime.length());

            // spol (musko = 0; zensko 1)
            int S = spol.isChecked() ? 0 : 1;

            // rand. br
            Random random = new Random();

            int R = random.nextInt(predvidanja.length / 2 + 1);

            // index stringa za ispis
            double ID = R
                    + ((double) PSI / DR)
                    * ((double) BSI / BSP)
                    + S;

            // pretvori u najveci cijeli (npr 5.2228 -> 5)
            int index = Math.floorMod((int) ID, predvidanja.length);

            // ispis predvidadnja
            pred_ispis.setTextColor(DEF_BOJA);
            pred_ispis.setText(predvidanja[index]);

            // promini sliku; maknuto
            // slika.setImageResource(R.drawable.obama);
        });
    }
}