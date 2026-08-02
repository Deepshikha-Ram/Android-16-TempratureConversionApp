package com.myapp.temperatureconverterapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    RadioButton CtoF, FtoC, CtoK, KtoC, FtoK, KtoF;
    EditText editText;
    RadioGroup radio1;
    Button conversion;
    TextView result;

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

        editText = findViewById(R.id.editText);
        radio1 = findViewById(R.id.radio1);
        conversion = findViewById(R.id.conversion);
        result = findViewById(R.id.displayOutput);

        CtoF = findViewById(R.id.CtoF);
        FtoC = findViewById(R.id.FtoC);
        CtoK = findViewById(R.id.CtoK);
        KtoC = findViewById(R.id.KtoC);
        FtoK = findViewById(R.id.FtoK);
        KtoF = findViewById(R.id.KtoF);

        conversion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String temp = editText.getText().toString();

                if (temp.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please enter temperature",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                double temp1 = Double.parseDouble(temp);

                double answer = 0;

                if (CtoF.isChecked()) {

                    answer = (temp1 * 9 / 5) + 32;
                    result.setText(String.format("Result : %.2f °F", answer));

                } else if (FtoC.isChecked()) {

                    answer = (temp1 - 32) * 5 / 9;
                    result.setText(String.format("Result : %.2f °C", answer));

                } else if (CtoK.isChecked()) {

                    answer = temp1 + 273.15;
                    result.setText(String.format("Result : %.2f K", answer));

                } else if (KtoC.isChecked()) {

                    answer = temp1 - 273.15;
                    result.setText(String.format("Result : %.2f °C", answer));

                } else if (FtoK.isChecked()) {

                    answer = (temp1 - 32) * 5 / 9 + 273.15;
                    result.setText(String.format("Result : %.2f K", answer));

                } else if (KtoF.isChecked()) {

                    answer = (temp1 - 273.15) * 9 / 5 + 32;
                    result.setText(String.format("Result : %.2f °F", answer));

                } else {

                    Toast.makeText(MainActivity.this,
                            "Please select a conversion",
                            Toast.LENGTH_SHORT).show();
                }


            }
        });
    }
}