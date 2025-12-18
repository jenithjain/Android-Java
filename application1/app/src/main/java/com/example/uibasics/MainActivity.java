package com.example.uibasics;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    private TextView txtview;
    private EditText edittext;
    @Override
    public void onClick(View view) {
//        int id = view.getId();
//        if (id == R.id.btnHello) {
//            System.out.println("hello");
//            TextView txtwel = findViewById(R.id.txtWelcomee);
//            txtwel.setText("Hello Usern!");
//        }
        int id = view.getId();

        if (id == R.id.btnHello) {
            Toast.makeText(this, "Hello Button Clicked!", Toast.LENGTH_SHORT).show();
            txtview.setText("Hello "+edittext.getText().toString()+"!");
        }
//        if(id==R.id.btnHello){
//            Toast.makeText(this, "Attempting to write", Toast.LENGTH_SHORT).show();
//        }
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
//        Button btnhel=findViewById(R.id.btnHello);
//        btnhel.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                System.out.println("Hello User!");
//            }
//        });


        Button btnhel = findViewById(R.id.btnHello);
        btnhel.setOnClickListener(this);

        edittext = findViewById(R.id.edtName);
        txtview = findViewById(R.id.txtHello);



//
//        btnhel.setOnLongClickListener(new View.OnLongClickListener() {
//            @Override
//            public boolean onLongClick(View view) {
//                Toast.makeText(MainActivity.this, "Button Long Clicked!", Toast.LENGTH_SHORT).show();
//                return true;
//            }
//        });

    }
//    public void onHello(View view){
//        TextView txtwel=findViewById(R.id.txtWelcomee);
//        txtwel.setText("Hello User!");
//
//
//
//    }
}