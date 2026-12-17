package com.example.p12andp13;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ListView listview;

    Spinner spinner;

    String[] games = {
            "Cricket",
            "Chess",
            "FootBall",
            "Kabaddi"
    };
    @SuppressLint("MissingInflateId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listview = findViewById(R.id.lstView);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(MainActivity.this,
            androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,games);
        listview.setAdapter(adapter);
        listview.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(MainActivity.this,"Selected Game :"+games[position],Toast.LENGTH_LONG).show();
            }
        });
        spinner=findViewById(R.id.spinner);
        ArrayAdapter<String> SpinnerAdapter=new ArrayAdapter<>(MainActivity.this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,games);
        SpinnerAdapter.setDropDownViewResource(android.R.layout.simple_dropdown_item_1line);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener(){
                    @Override
                    public void onItemSelected(
                            AdapterView<?>parent,
                            View view,
                            int position,
                            long id) {
                        Toast.makeText(MainActivity.this,"selected Game:"+games[position],Toast.LENGTH_SHORT).show();
                    }
                @Override
                    public void  onNothingSelected(
                            AdapterView<?> parent){

                }

                }
        );
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}