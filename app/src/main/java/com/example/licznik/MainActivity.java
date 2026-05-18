package com.example.licznik;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private int _counter = 0;
    private TextView textCounter;
    private Button btnIncrease, btnDecrease, btnReset, btnSet;
    private EditText editNumber;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        textCounter = findViewById(R.id.textview_counter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void inc(View view) {
        _counter++;
        //wyszukuje kontrolkę
        updateCounterView();
    }

    private void updateCounterView() {
        TextView textView = (TextView) findViewById(R.id.textview_counter);
        String strCounter = String.valueOf(_counter);
        textView.setText(strCounter);
    }

    public void dec(View view) {
        _counter--;
        updateCounterView();
    }

    public void zero(View view) {
        _counter = 0;
        updateCounterView();
    }

    public void setCounter(View view) {

        EditText editText = findViewById(R.id.edit_number);

        try {
            _counter = Integer.parseInt(editText.getText().toString());
            updateCounterView();
        }
        catch (NumberFormatException e) {
            textCounter.setText(String.valueOf(_counter));
        }
    }
}