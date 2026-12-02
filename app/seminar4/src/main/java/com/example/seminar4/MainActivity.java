package com.example.seminar4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView tvRezultat;

    private ArrayList<Operatie> listaOperatii = new ArrayList<>();

    private static OperatieDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        database = Room.databaseBuilder(
                this,
                OperatieDatabase.class,
                "OperatieDatabase"
        ).allowMainThreadQueries().build();

        tvRezultat = findViewById(R.id.tv_rezultat);
        Button btnDeschideFormular = findViewById(R.id.btn_deschide_formular);

        btnDeschideFormular.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, OperatieActivity.class);
            startActivityForResult(intent, 1);
        });

        Button btnDeschideListView = findViewById(R.id.btn_deschidere_listView);

        btnDeschideListView.setOnClickListener(v->{
            Intent intent = new Intent(MainActivity.this, ActivitateLista.class);
            intent.putParcelableArrayListExtra("lista_operatii", listaOperatii);
            startActivity(intent);
        });

        Button btn_img_lv = findViewById(R.id.btn_google);

        btn_img_lv.setOnClickListener(v->{
            Intent intent = new Intent(MainActivity.this, ImagesActivity.class);
            startActivity(intent);
        });
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            Operatie opReturnata = (Operatie) data.getParcelableExtra("operatie_rezultat");

            if (opReturnata != null) {
                listaOperatii.add(opReturnata);
                tvRezultat.setText(opReturnata.toString());
                Toast.makeText(this, "Obiect creat de: " + opReturnata.getnOperator(), Toast.LENGTH_LONG).show();

            }
        }
    }
    public void selectMethod(View view) {
        List<Operatie> listaDBOperatii=database.operatieDao().getAllOperatii();
        Toast.makeText(this, listaDBOperatii.toString(), Toast.LENGTH_SHORT).show();
    }

    public void insertMethod(Operatie operatie) {
        database.operatieDao().insertOperatie(operatie);
    }

}