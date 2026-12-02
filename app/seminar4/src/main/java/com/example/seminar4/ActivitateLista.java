package com.example.seminar4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;

public class ActivitateLista extends AppCompatActivity {

    public ArrayList<Operatie> lista;
    //public ArrayAdapter<Operatie> adapter;
    private int idModificat = 0;
    private OperatieAdapter adapter = null;
    private static OperatieDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        database = Room.databaseBuilder(
                this,
                OperatieDatabase.class,
                "OperatieDatabase"
        ).allowMainThreadQueries().build();
        setContentView(R.layout.activity_activitate_lista);
        ListView listView = findViewById(R.id.listView_afisare);
        EditText et = findViewById(R.id.et_filtru);

        lista = getIntent().getParcelableArrayListExtra("lista_operatii");

        Toast.makeText(this, "Lista primită are: " + lista.size() + " elemente", Toast.LENGTH_LONG).show();
        if (lista == null) {
            lista = new ArrayList<>();
        }
        List<Operatie> listaDb = selectMethod();
        lista.addAll(listaDb);
        lista.add(new Operatie("Ingineresc", "Operatie Test", "Operator Test", 9.5f, true));
        adapter = new OperatieAdapter(lista, ActivitateLista.this, R.layout.custom_layout_lv);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intentModifica = new Intent(getApplicationContext(), OperatieActivity.class);
            intentModifica.putExtra("operatie", lista.get(position));
            idModificat = position;
            startActivityForResult(intentModifica, 209);
            Operatie opSelectata = lista.get(position);
            Toast.makeText(getApplicationContext(), lista.get(position).toString(), Toast.LENGTH_SHORT).show();
        });
        listView.setOnItemLongClickListener((parent, view, position, id) -> {

            lista.remove(position);
            adapter.notifyDataSetChanged();
            Toast.makeText(ActivitateLista.this, "Obiect șters", Toast.LENGTH_SHORT).show();
            return true;
        });
        Button btn = findViewById(R.id.filteredselect);
        btn.setOnClickListener(v -> {
            if(et.getText().toString().trim().isEmpty()){
                return;
            }
            int id = Integer.parseInt(et.getText().toString().trim());
            Operatie op = selectMethodbyId(id);
            Toast.makeText(this, op.toString(), Toast.LENGTH_SHORT).show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            if (requestCode == 209) {
                Operatie operatieEditata = data.getParcelableExtra("operatie_rezultat");
                if (operatieEditata != null) {
                    lista.set(idModificat, operatieEditata);
                    adapter.notifyDataSetChanged();
                }
            }
        }
    }
    public List<Operatie> selectMethod() {
       List<Operatie> listaDBOperatii=database.operatieDao().getAllOperatii();
       return listaDBOperatii;
    }

    public Operatie selectMethodbyId(int id)
    {   List<Operatie> listaDBOperatii=database.operatieDao().getAllOperatii();
        return listaDBOperatii.get(id);
    }


}