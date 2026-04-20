package com.example.radiobtn;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RadioGroup genderGroup, langGroup, expGroup;
    Button btnSubmit;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        genderGroup = findViewById(R.id.genderGroup);
        langGroup = findViewById(R.id.langGroup);
        expGroup = findViewById(R.id.expGroup);
        btnSubmit = findViewById(R.id.btnSubmit);
        resultText = findViewById(R.id.resultText);

        btnSubmit.setOnClickListener(v -> {

            int genderId = genderGroup.getCheckedRadioButtonId();
            int langId = langGroup.getCheckedRadioButtonId();
            int expId = expGroup.getCheckedRadioButtonId();

            if (genderId == -1 || langId == -1 || expId == -1) {
                Toast.makeText(MainActivity.this,
                        "Please select all options", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton gender = findViewById(genderId);
            RadioButton lang = findViewById(langId);
            RadioButton exp = findViewById(expId);

            String result = "Gender: " + gender.getText() +
                    "\nLanguage: " + lang.getText() +
                    "\nExperience: " + exp.getText();

            if (exp.getText().toString().equals("Expert")) {
                result += "\n\n🔥 You are a PRO!";
            } else if (exp.getText().toString().equals("Beginner")) {
                result += "\n\n💡 Keep Learning!";
            }

            resultText.setText(result);

            Toast.makeText(MainActivity.this,
                    "Submitted ✅", Toast.LENGTH_SHORT).show();
        });
    }
}