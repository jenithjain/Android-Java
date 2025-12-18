package com.example.uiinterfaces3;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private CheckBox checkBoxHarry, checkBoxMatrix, checkBoxJoker;
    private RadioGroup rgMaritalStatus;
    private ProgressBar progress;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        checkBoxHarry = findViewById(R.id.checkboxHarry);
        checkBoxMatrix = findViewById(R.id.checkboxMatrix);
        checkBoxJoker = findViewById(R.id.checkboxJoker);

        progress= findViewById(R.id.progressBarLoading);

        Thread t=new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i=0;i<=10;i++){
                    progress.incrementProgressBy(i*10)
                    ;
                    SystemClock.sleep(500);
                }
            }
        });
        t.start();
        rgMaritalStatus = findViewById(R.id.radioGroupMaritalStatus);

        rgMaritalStatus.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {


                if (checkedId == R.id.rbMarried) {
                    Toast.makeText(MainActivity.this, "Married", Toast.LENGTH_SHORT).show();
//                    progress.setVisibility(View.VISIBLE);
                }
                else if (checkedId == R.id.rbSingle) {
                    Toast.makeText(MainActivity.this, "Single", Toast.LENGTH_SHORT).show();
//                    progress.setVisibility(View.GONE);
                }
                else if (checkedId == R.id.rbInRel) {
                    Toast.makeText(MainActivity.this, "In a Relationship", Toast.LENGTH_SHORT).show();
                }
            }
        });





        if(checkBoxHarry.isChecked()){
            Toast.makeText(MainActivity.this,
                    "You have watched Harry Potter, Yay!", Toast.LENGTH_SHORT).show();
        }
        else {
            Toast.makeText(MainActivity.this,
                    "You unchecked Harry Potter", Toast.LENGTH_SHORT).show();
        }
        // Listener for Harry Potter checkbox
        checkBoxHarry.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                if (isChecked) {
                    Toast.makeText(MainActivity.this,
                            "You have watched Harry Potter, Yay!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this,
                            "You unchecked Harry Potter", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}