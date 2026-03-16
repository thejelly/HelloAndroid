package com.example.helloandroid;

import android.os.Bundle;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    int year;
    int month;
    int day;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.test);

        DatePicker datePicker = findViewById(R.id.dp);
        datePicker.setOnDateChangedListener(new DatePicker.OnDateChangedListener() {
            @Override
            public void onDateChanged(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                year =  datePicker.getYear();
                month = datePicker.getMonth()+1;
                day = datePicker.getDayOfMonth();
                String str = year+"年"+month+"月"+day+"日开学了";
                showDate(str);

            }
        });






    }
    public void showDate(String string){
        EditText editText = findViewById(R.id.editTextText2);
        editText.setText(string);
        Toast.makeText(this, string, Toast.LENGTH_SHORT).show();
    }
}