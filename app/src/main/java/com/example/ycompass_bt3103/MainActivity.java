package com.example.ycompass_bt3103;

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

    EditText PRELIM, MIDTERM, PREFINAL, FINAL;
    Button btn_calculate, btnReset;
    Button reset;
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

        btnReset = findViewById(R.id.btnReset);
        PRELIM = findViewById(R.id.PRELIM);
        MIDTERM = findViewById(R.id.MIDTERM);
        PREFINAL = findViewById(R.id.PREFINAL);
        FINAL = findViewById(R.id.FINAL);

        btn_calculate = findViewById(R.id.btn_calculate);
        result = findViewById(R.id.result);

        btn_calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double prelim = Double.parseDouble(PRELIM.getText().toString());
                double midterm = Double.parseDouble(MIDTERM.getText().toString());
                double prefinal = Double.parseDouble(PREFINAL.getText().toString());
                double finals = Double.parseDouble(FINAL.getText().toString());

                double finalGrade =
                        (prelim * 0.20) +
                                (midterm * 0.20) +
                                (prefinal * 0.20) +
                                (finals * 0.40);

                result.setText(String.format("Final Grade:  %.2f", finalGrade));
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PRELIM.setText("");
                MIDTERM.setText("");
                PREFINAL.setText("");
                FINAL.setText("");
                result.setText("00");
            }
        });

    }
}
